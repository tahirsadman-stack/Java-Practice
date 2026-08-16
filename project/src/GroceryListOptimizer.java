import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================================
 *  GroceryListOptimizer
 * ============================================================================
 *  A single-file Java Swing application demonstrating the four pillars of
 *  Object-Oriented Programming:
 *
 *    1. ABSTRACTION   -> the abstract class GroceryItem defines WHAT every
 *                         grocery item must be able to do (getAisleCategory)
 *                         without saying HOW each type does it.
 *    2. ENCAPSULATION -> every item's fields (name, quantity, etc.) are
 *                         private and only reachable through public
 *                         getters/setters.
 *    3. INHERITANCE   -> Produce, Dairy, and Pantry all extend GroceryItem
 *                         and inherit its shared state/behavior.
 *    4. POLYMORPHISM  -> each subclass overrides getAisleCategory() and is
 *                         treated uniformly as a GroceryItem throughout the
 *                         GUI code, even though each behaves differently.
 *    5. INTERFACES    -> Perishable is implemented by Produce and Dairy
 *                         (but NOT Pantry) to add spoilage behavior only
 *                         where it makes sense.
 *    6. FILE HANDLING -> File > Save List / Open List uses java.io
 *                         (BufferedReader/BufferedWriter) plus a JFileChooser
 *                         to persist both lists to a plain-text file and
 *                         read them back. The app also auto-saves to
 *                         "grocery_autosave.txt" on exit and auto-loads it
 *                         on startup, so your data survives closing the app.
 *
 *  GUI: a JTabbedPane splits the app into a "To Buy" tab (items grouped by
 *  aisle, each with a "Mark as Bought" button) and an "In Fridge" tab
 *  (a JTable whose rows are color-highlighted based on how soon the item
 *  will spoil, with a "Remove Selected" button to delete items once
 *  they've been eaten or have spoiled).
 * ============================================================================
 */
public class GroceryListOptimizer extends JFrame {

    // ------------------------------------------------------------------
    //  Application data: the two "lists" the whole app revolves around.
    //  Declared as List<GroceryItem> so we can store any subclass
    //  polymorphically.
    // ------------------------------------------------------------------
    private final List<GroceryItem> toBuyItems;
    private final List<GroceryItem> fridgeItems;

    // Plain-text file the app auto-saves to on exit and auto-loads on
    // startup, so grocery data survives closing/reopening the program even
    // without the user explicitly choosing File > Save.
    private static final String AUTO_SAVE_FILENAME = "grocery_autosave.txt";

    // ------------------------------------------------------------------
    //  Input form components
    // ------------------------------------------------------------------
    private JTextField nameField;
    private JTextField quantityField;
    private JTextField daysField;
    private JComboBox<String> categoryCombo;
    private JButton addButton;

    // ------------------------------------------------------------------
    //  "To Buy" tab: a vertically-stacked panel (inside a scroll pane)
    //  that we rebuild every time the list changes so items stay grouped
    //  by aisle.
    // ------------------------------------------------------------------
    private JPanel toBuyContainer;

    // ------------------------------------------------------------------
    //  "In Fridge" tab: a JTable backed by a DefaultTableModel.
    // ------------------------------------------------------------------
    private DefaultTableModel fridgeTableModel;
    private JTable fridgeTable;
    private JLabel todayLabel;

    /**
     * Builds the entire GUI. Swing components should only be touched on
     * the Event Dispatch Thread, so this constructor is invoked from
     * main() via SwingUtilities.invokeLater.
     */
    public GroceryListOptimizer() {
        super("Grocery List Optimizer");

        toBuyItems = new ArrayList<>();
        fridgeItems = new ArrayList<>();

        // Restore last session's data (if any) before building the UI, so
        // the very first render already shows it.
        attemptAutoLoad();

        // We handle the close ourselves (auto-save, then exit) instead of
        // using EXIT_ON_CLOSE directly.
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                exitApplication();
            }
        });

        setLayout(new BorderLayout());
        setJMenuBar(buildMenuBar());

        add(buildInputPanel(), BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("To Buy", buildToBuyTab());
        tabbedPane.addTab("In Fridge", buildFridgeTab());
        add(tabbedPane, BorderLayout.CENTER);

        // Render the initial (empty) state of both tabs.
        refreshToBuyPanel();
        refreshFridgeTable();

        // Days-until-spoiled is now computed live from the real calendar
        // date (see SimClock / Produce / Dairy). This timer periodically
        // re-renders both tabs so the countdown and color highlighting stay
        // accurate as real days pass, even if the user never touches the
        // form. A 1-minute interval is cheap and means the display updates
        // within a minute of the clock rolling over to a new day.
        javax.swing.Timer autoRefreshTimer = new javax.swing.Timer(60_000, e -> {
            refreshToBuyPanel();
            refreshFridgeTable();
        });
        autoRefreshTimer.start();

        setMinimumSize(new Dimension(760, 560));
        setSize(820, 620);
        setLocationRelativeTo(null);
    }

    // ========================================================================
    //  FILE HANDLING
    // ========================================================================
    //  Two ways to persist data, both built on plain java.io:
    //    1. Explicit File > Save List / Open List, via JFileChooser, so the
    //       user can name and locate files themselves.
    //    2. Silent auto-save on exit / auto-load on startup to a fixed file
    //       (AUTO_SAVE_FILENAME), so closing and reopening the app doesn't
    //       lose data even if the user never opens the File menu.
    //
    //  File format: one grocery item per line, pipe-delimited:
    //      LIST | TYPE | NAME | QUANTITY | INITIAL_DAYS_UNTIL_SPOILED | DATE_ADDED
    //  e.g.  TOBUY|PRODUCE|Banana|6|5|2026-08-01
    //        FRIDGE|PANTRY|Rice|2|0|-
    //  Storing the ORIGINAL add-date (not just "days left") means that when
    //  a file is reloaded, getDaysUntilSpoiled() still counts down correctly
    //  from the real date, instead of resetting the countdown to full.
    // ========================================================================

    private JMenuBar buildMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem saveItem = new JMenuItem("Save List As...");
        saveItem.addActionListener(e -> handleSaveAs());
        fileMenu.add(saveItem);

        JMenuItem openItem = new JMenuItem("Open List...");
        openItem.addActionListener(e -> handleOpen());
        fileMenu.add(openItem);

        fileMenu.addSeparator();

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> exitApplication());
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        return menuBar;
    }

    /** Lets the user pick a file and writes both lists to it. */
    private void handleSaveAs() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save Grocery List");
        chooser.setFileFilter(new FileNameExtensionFilter("Grocery List Files (*.txt)", "txt"));
        chooser.setSelectedFile(new File("grocery_list.txt"));

        int result = chooser.showSaveDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".txt")) {
            file = new File(file.getParentFile(), file.getName() + ".txt");
        }

        try {
            writeItemsToFile(file, toBuyItems, fridgeItems);
            JOptionPane.showMessageDialog(this,
                    "Grocery list saved to:\n" + file.getAbsolutePath(),
                    "Save Successful", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Could not save the file:\n" + ex.getMessage(),
                    "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Lets the user pick a file and replaces both lists with its contents. */
    private void handleOpen() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Open Grocery List");
        chooser.setFileFilter(new FileNameExtensionFilter("Grocery List Files (*.txt)", "txt"));

        int result = chooser.showOpenDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();
        try {
            List<GroceryItem> loadedToBuy = new ArrayList<>();
            List<GroceryItem> loadedFridge = new ArrayList<>();
            readItemsFromFile(file, loadedToBuy, loadedFridge);

            toBuyItems.clear();
            toBuyItems.addAll(loadedToBuy);
            fridgeItems.clear();
            fridgeItems.addAll(loadedFridge);

            refreshToBuyPanel();
            refreshFridgeTable();

            JOptionPane.showMessageDialog(this,
                    "Grocery list loaded from:\n" + file.getAbsolutePath(),
                    "Load Successful", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            // Covers file-not-found, malformed lines, and bad numbers/dates
            // inside the file -- readItemsFromFile wraps all of those into
            // an IOException with a helpful message.
            JOptionPane.showMessageDialog(this,
                    "Could not read the file:\n" + ex.getMessage(),
                    "Load Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Called once, before the UI is built, to restore the last session. */
    private void attemptAutoLoad() {
        File autoSaveFile = new File(AUTO_SAVE_FILENAME);
        if (!autoSaveFile.exists()) {
            return;
        }
        try {
            List<GroceryItem> loadedToBuy = new ArrayList<>();
            List<GroceryItem> loadedFridge = new ArrayList<>();
            readItemsFromFile(autoSaveFile, loadedToBuy, loadedFridge);
            toBuyItems.addAll(loadedToBuy);
            fridgeItems.addAll(loadedFridge);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null,
                    "Your previous auto-saved list could not be loaded (the file may be "
                            + "corrupted):\n" + ex.getMessage() + "\n\nStarting with an empty list.",
                    "Auto-Load Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    /** Auto-saves (without any dialogs) then shuts the app down. */
    private void exitApplication() {
        try {
            writeItemsToFile(new File(AUTO_SAVE_FILENAME), toBuyItems, fridgeItems);
        } catch (IOException ex) {
            // Non-fatal: still let the user exit even if the auto-save
            // failed (e.g. read-only working directory).
            System.err.println("Auto-save failed: " + ex.getMessage());
        }
        dispose();
        System.exit(0);
    }

    /**
     * Writes both lists to a plain-text file, one pipe-delimited line per
     * item. Static and dependency-free (aside from the model classes) so it
     * can be unit-tested independently of the GUI.
     */
    private static void writeItemsToFile(File file, List<GroceryItem> toBuy, List<GroceryItem> fridge)
            throws IOException {
        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(file)))) {
            writer.println("# GroceryListOptimizer save file");
            writer.println("# LIST|TYPE|NAME|QUANTITY|INITIAL_DAYS_UNTIL_SPOILED|DATE_ADDED");
            for (GroceryItem item : toBuy) {
                writer.println(serializeItem("TOBUY", item));
            }
            for (GroceryItem item : fridge) {
                writer.println(serializeItem("FRIDGE", item));
            }
        }
    }

    /** Turns one GroceryItem into a single pipe-delimited line of text. */
    private static String serializeItem(String listName, GroceryItem item) {
        // The delimiter is "|", so guard against item names that happen to
        // contain one.
        String safeName = item.getName().replace("|", "/").trim();

        if (item instanceof Produce) {
            Produce produce = (Produce) item;
            return String.join("|", listName, "PRODUCE", safeName,
                    String.valueOf(produce.getQuantity()),
                    String.valueOf(produce.getInitialDaysUntilSpoiled()),
                    produce.getDateAdded().toString());
        } else if (item instanceof Dairy) {
            Dairy dairy = (Dairy) item;
            return String.join("|", listName, "DAIRY", safeName,
                    String.valueOf(dairy.getQuantity()),
                    String.valueOf(dairy.getInitialDaysUntilSpoiled()),
                    dairy.getDateAdded().toString());
        } else {
            // Pantry: no spoilage fields, so they're written as placeholders.
            return String.join("|", listName, "PANTRY", safeName,
                    String.valueOf(item.getQuantity()), "0", "-");
        }
    }

    /**
     * Reads a save file back into two output lists, reconstructing the
     * correct GroceryItem subclass per line (polymorphism again: the caller
     * just gets back a List&lt;GroceryItem&gt; and doesn't need to know
     * which concrete type each entry is).
     *
     * Any structural problem (missing fields, bad numbers, bad dates,
     * unrecognized type/list names) is caught and re-thrown as an
     * IOException with a line number, so the GUI can show one clear error
     * dialog instead of crashing.
     */
    private static void readItemsFromFile(File file, List<GroceryItem> outToBuy, List<GroceryItem> outFridge)
            throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue; // blank lines and comments are allowed
                }

                String[] parts = line.split("\\|", -1);
                if (parts.length != 6) {
                    throw new IOException("Malformed entry on line " + lineNumber + ": \"" + line + "\"");
                }

                try {
                    String listName = parts[0];
                    String type = parts[1];
                    String name = parts[2];
                    int quantity = Integer.parseInt(parts[3]);
                    int initialDays = Integer.parseInt(parts[4]);
                    String dateText = parts[5];

                    GroceryItem item;
                    switch (type) {
                        case "PRODUCE":
                            item = new Produce(name, quantity, initialDays, LocalDate.parse(dateText));
                            break;
                        case "DAIRY":
                            item = new Dairy(name, quantity, initialDays, LocalDate.parse(dateText));
                            break;
                        case "PANTRY":
                            item = new Pantry(name, quantity);
                            break;
                        default:
                            throw new IOException("Unknown item type \"" + type + "\" on line " + lineNumber);
                    }

                    if ("TOBUY".equals(listName)) {
                        outToBuy.add(item);
                    } else if ("FRIDGE".equals(listName)) {
                        outFridge.add(item);
                    } else {
                        throw new IOException("Unknown list name \"" + listName + "\" on line " + lineNumber);
                    }
                } catch (NumberFormatException | DateTimeParseException ex) {
                    throw new IOException("Bad quantity/day/date value on line " + lineNumber + ": " + ex.getMessage());
                }
            }
        }
    }

    // ========================================================================
    //  INPUT FORM
    // ========================================================================

    /**
     * Builds the "Add New Grocery Item" form at the top of the window.
     */
    private JPanel buildInputPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Add New Grocery Item"),
                BorderFactory.createEmptyBorder(8, 10, 10, 10)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Item Name:"), gbc);

        gbc.gridx = 1;
        nameField = new JTextField(16);
        panel.add(nameField, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Quantity:"), gbc);

        gbc.gridx = 3;
        quantityField = new JTextField(6);
        panel.add(quantityField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Category:"), gbc);

        gbc.gridx = 1;
        categoryCombo = new JComboBox<>(new String[]{"Produce", "Dairy", "Pantry"});
        panel.add(categoryCombo, gbc);

        gbc.gridx = 2;
        panel.add(new JLabel("Days Until Spoiled:"), gbc);

        gbc.gridx = 3;
        daysField = new JTextField(6);
        panel.add(daysField, gbc);

        // "Days Until Spoiled" is only meaningful for perishable categories.
        // We disable/clear the field whenever a non-perishable category
        // (Pantry) is selected.
        categoryCombo.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String selected = (String) e.getItem();
                boolean perishable = selected.equals("Produce") || selected.equals("Dairy");
                daysField.setEnabled(perishable);
                if (!perishable) {
                    daysField.setText("");
                }
            }
        });

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 6, 4, 6);
        addButton = new JButton("Add Item");
        addButton.addActionListener(e -> handleAddItem());
        panel.add(addButton, gbc);

        return panel;
    }

    /**
     * Validates the form, instantiates the correct GroceryItem subclass
     * (polymorphism in action), and adds it to the "To Buy" list.
     */
    private void handleAddItem() {
        // --- Validate item name ---
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            showError("Please enter an item name.");
            return;
        }

        // --- Validate quantity (catches letters / non-numeric input) ---
        int quantity;
        try {
            quantity = Integer.parseInt(quantityField.getText().trim());
            if (quantity <= 0) {
                showError("Quantity must be a positive whole number.");
                return;
            }
        } catch (NumberFormatException ex) {
            showError("Quantity must be a whole number (e.g. 3), not text.");
            return;
        }

        String category = (String) categoryCombo.getSelectedItem();
        GroceryItem newItem;

        if ("Produce".equals(category) || "Dairy".equals(category)) {
            // --- Validate days until spoiled for perishable items ---
            int days;
            try {
                days = Integer.parseInt(daysField.getText().trim());
                if (days < 0) {
                    showError("Days Until Spoiled cannot be negative.");
                    return;
                }
            } catch (NumberFormatException ex) {
                showError("Days Until Spoiled must be a whole number (e.g. 5).");
                return;
            }

            newItem = "Produce".equals(category)
                    ? new Produce(name, quantity, days)
                    : new Dairy(name, quantity, days);
        } else {
            newItem = new Pantry(name, quantity);
        }

        toBuyItems.add(newItem);
        refreshToBuyPanel();
        clearInputFields();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    private void clearInputFields() {
        nameField.setText("");
        quantityField.setText("");
        daysField.setText("");
        categoryCombo.setSelectedIndex(0);
        nameField.requestFocusInWindow();
    }

    // ========================================================================
    //  "TO BUY" TAB
    // ========================================================================

    private JComponent buildToBuyTab() {
        toBuyContainer = new JPanel();
        toBuyContainer.setLayout(new BoxLayout(toBuyContainer, BoxLayout.Y_AXIS));
        toBuyContainer.setBackground(Color.WHITE);
        toBuyContainer.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JScrollPane scrollPane = new JScrollPane(toBuyContainer);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        return scrollPane;
    }

    /**
     * Rebuilds the "To Buy" tab from scratch, grouping items by the
     * polymorphic result of getAisleCategory(). This is where polymorphism
     * drives the UI: we never check "if item is a Produce" here -- we just
     * ask each item what aisle it belongs in.
     */
    private void refreshToBuyPanel() {
        toBuyContainer.removeAll();

        String[] categories = {"Produce Aisle", "Dairy Aisle", "Pantry Aisle"};
        Color[] headerColors = {
                new Color(198, 239, 206), // soft green  - Produce
                new Color(198, 217, 241), // soft blue   - Dairy
                new Color(255, 229, 153)  // soft orange - Pantry
        };

        boolean anyItems = false;

        for (int i = 0; i < categories.length; i++) {
            String category = categories[i];

            List<GroceryItem> group = new ArrayList<>();
            for (GroceryItem item : toBuyItems) {
                if (item.getAisleCategory().equals(category)) {
                    group.add(item);
                }
            }
            if (group.isEmpty()) {
                continue;
            }
            anyItems = true;

            JLabel header = new JLabel(category);
            header.setFont(new Font("SansSerif", Font.BOLD, 16));
            header.setOpaque(true);
            header.setBackground(headerColors[i]);
            header.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
            header.setAlignmentX(Component.LEFT_ALIGNMENT);
            header.setMaximumSize(new Dimension(Integer.MAX_VALUE, header.getPreferredSize().height));
            toBuyContainer.add(header);
            toBuyContainer.add(Box.createVerticalStrut(4));

            for (GroceryItem item : group) {
                toBuyContainer.add(createToBuyRow(item));
                toBuyContainer.add(Box.createVerticalStrut(2));
            }
            toBuyContainer.add(Box.createVerticalStrut(12));
        }

        if (!anyItems) {
            JLabel empty = new JLabel("Your shopping list is empty. Add an item above to get started.");
            empty.setForeground(Color.GRAY);
            empty.setAlignmentX(Component.LEFT_ALIGNMENT);
            toBuyContainer.add(empty);
        }

        toBuyContainer.revalidate();
        toBuyContainer.repaint();
    }

    /**
     * Builds a single row for the "To Buy" list. The row shows the item's
     * name/quantity (and, for Perishable items, days until spoiled) plus a
     * "Mark as Bought" button that moves it to the fridge.
     */
    private JPanel createToBuyRow(final GroceryItem item) {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        row.setBackground(Color.WHITE);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

        StringBuilder detail = new StringBuilder();
        detail.append(item.getName()).append("   (Qty: ").append(item.getQuantity()).append(")");

        // instanceof check against the INTERFACE, not a concrete class --
        // this lets Produce and Dairy share spoilage behavior without
        // Pantry needing to know anything about it.
        if (item instanceof Perishable) {
            int days = ((Perishable) item).getDaysUntilSpoiled();
            detail.append("   -  Spoils in ").append(days).append(" day(s)");
        }

        JLabel label = new JLabel(detail.toString());
        row.add(label, BorderLayout.CENTER);

        JButton boughtButton = new JButton("Mark as Bought");
        boughtButton.addActionListener(e -> markAsBought(item));
        row.add(boughtButton, BorderLayout.EAST);

        return row;
    }

    /**
     * Moves an item from the "To Buy" list into the "In Fridge" list and
     * refreshes both tabs.
     */
    private void markAsBought(GroceryItem item) {
        toBuyItems.remove(item);
        fridgeItems.add(item);
        refreshToBuyPanel();
        refreshFridgeTable();
    }

    // ========================================================================
    //  "IN FRIDGE" TAB
    // ========================================================================

    private JComponent buildFridgeTab() {
        String[] columns = {"Item Name", "Category", "Quantity", "Days Until Spoiled", "Status"};

        fridgeTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // The fridge table is read-only; items are only added via
                // "Mark as Bought".
                return false;
            }
        };

        fridgeTable = new JTable(fridgeTableModel);
        fridgeTable.setRowHeight(28);
        fridgeTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        fridgeTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        fridgeTable.getTableHeader().setReorderingAllowed(false);
        fridgeTable.setFillsViewportHeight(true);

        // Let the user select one row, or several at once (e.g. click the
        // first spoiled row, shift-click the last, then remove them all in
        // one go via "Remove Selected").
        fridgeTable.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        // A single custom renderer, applied to every column, is responsible
        // for the yellow/red spoilage highlighting.
        fridgeTable.setDefaultRenderer(Object.class, new FridgeRowRenderer());

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(buildFridgeToolbar(), BorderLayout.NORTH);
        panel.add(new JScrollPane(fridgeTable), BorderLayout.CENTER);
        panel.add(buildFridgeLegend(), BorderLayout.SOUTH);
        return panel;
    }

    /**
     * Top bar for the fridge tab: shows the current date the app is using
     * for spoilage calculations, plus two controls:
     *   - "Remove Selected" deletes the item(s) currently selected in the
     *     table -- this is how an item leaves the fridge once it has been
     *     eaten or has spoiled beyond saving.
     *   - "Simulate Next Day" fast-forwards the app's internal clock for
     *     testing/demo purposes instead of waiting a real 24 hours.
     */
    private JPanel buildFridgeToolbar() {
        JPanel toolbar = new JPanel(new BorderLayout());
        toolbar.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        todayLabel = new JLabel();
        todayLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        todayLabel.setForeground(Color.DARK_GRAY);
        updateTodayLabel();
        toolbar.add(todayLabel, BorderLayout.WEST);

        // Group both action buttons together on the right side of the bar.
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));

        JButton removeButton = new JButton("Remove Selected");
        removeButton.setToolTipText("Remove the selected item(s) from the fridge (e.g. once eaten or spoiled).");
        removeButton.addActionListener(e -> handleRemoveSelectedFridgeItems());
        buttonsPanel.add(removeButton);

        JButton simulateButton = new JButton("Simulate Next Day \u25B6");
        simulateButton.setToolTipText("Advance the app's internal clock by one day (for testing/demo).");
        simulateButton.addActionListener(e -> {
            SimClock.advanceDay();
            updateTodayLabel();
            refreshToBuyPanel();
            refreshFridgeTable();
        });
        buttonsPanel.add(simulateButton);

        toolbar.add(buttonsPanel, BorderLayout.EAST);

        return toolbar;
    }

    /**
     * Removes whichever row(s) are currently selected in the fridge table
     * from the fridgeItems list -- the mechanism for clearing out items
     * once they've been eaten or have spoiled past the point of use.
     * Asks for confirmation first, since deletion can't be undone.
     */
    private void handleRemoveSelectedFridgeItems() {
        int[] selectedViewRows = fridgeTable.getSelectedRows();
        if (selectedViewRows.length == 0) {
            JOptionPane.showMessageDialog(this,
                    "Select one or more items in the table first.",
                    "Nothing Selected", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Resolve view-row indices to the actual GroceryItem objects BEFORE
        // removing anything -- indices would shift mid-removal otherwise.
        List<GroceryItem> toRemove = new ArrayList<>();
        for (int viewRow : selectedViewRows) {
            int modelRow = fridgeTable.convertRowIndexToModel(viewRow);
            if (modelRow >= 0 && modelRow < fridgeItems.size()) {
                toRemove.add(fridgeItems.get(modelRow));
            }
        }

        String message = (toRemove.size() == 1)
                ? "Remove \"" + toRemove.get(0).getName() + "\" from the fridge?"
                : "Remove " + toRemove.size() + " selected items from the fridge?";

        int confirm = JOptionPane.showConfirmDialog(this, message,
                "Confirm Remove", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        fridgeItems.removeAll(toRemove);
        refreshFridgeTable();
    }

    private void updateTodayLabel() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy");
        todayLabel.setText("Today: " + SimClock.today().format(fmt));
    }

    /**
     * Rebuilds the fridge table's rows from the fridgeItems list. This is
     * called every time an item is added to (or, in a fuller app, removed
     * from) the fridge.
     */
    private void refreshFridgeTable() {
        fridgeTableModel.setRowCount(0);

        for (GroceryItem item : fridgeItems) {
            String daysText;
            String status;

            if (item instanceof Perishable) {
                int days = ((Perishable) item).getDaysUntilSpoiled();
                daysText = String.valueOf(days);
                if (days <= 0) {
                    status = "Expired";
                } else if (days <= 2) {
                    status = "Use Soon";
                } else {
                    status = "Fresh";
                }
            } else {
                daysText = "N/A";
                status = "Shelf Stable";
            }

            fridgeTableModel.addRow(new Object[]{
                    item.getName(),
                    item.getAisleCategory(),
                    item.getQuantity(),
                    daysText,
                    status
            });
        }
    }

    /**
     * A small color-key panel explaining what each highlight color means.
     */
    private JPanel buildFridgeLegend() {
        JPanel legend = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 6));
        legend.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        legend.add(legendSwatch(new Color(204, 255, 204), "Fresh"));
        legend.add(legendSwatch(new Color(255, 255, 153), "Use Soon (\u2264 2 days)"));
        legend.add(legendSwatch(new Color(255, 153, 153), "Expired"));
        legend.add(legendSwatch(Color.WHITE, "Shelf Stable (Pantry)"));
        return legend;
    }

    private JPanel legendSwatch(Color color, String text) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        JLabel swatch = new JLabel("    ");
        swatch.setOpaque(true);
        swatch.setBackground(color);
        swatch.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        p.add(swatch);
        p.add(new JLabel(text));
        return p;
    }

    /**
     * Custom cell renderer for the fridge JTable. It looks up the actual
     * GroceryItem behind each row and colors the row according to
     * Perishable.getDaysUntilSpoiled() -- this is the "functional logic &
     * visual highlighting" requirement.
     *
     * Declared as a non-static inner class so it can directly read the
     * outer class's fridgeItems field.
     */
    private class FridgeRowRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                         boolean isSelected, boolean hasFocus,
                                                         int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            int modelRow = table.convertRowIndexToModel(row);
            Color background = Color.WHITE;

            if (modelRow >= 0 && modelRow < fridgeItems.size()) {
                GroceryItem item = fridgeItems.get(modelRow);
                if (item instanceof Perishable) {
                    int days = ((Perishable) item).getDaysUntilSpoiled();
                    if (days <= 0) {
                        background = new Color(255, 153, 153); // expired -> red
                    } else if (days <= 2) {
                        background = new Color(255, 255, 153); // expiring soon -> yellow
                    } else {
                        background = new Color(204, 255, 204); // fresh -> green
                    }
                }
            }

            c.setBackground(isSelected ? background.darker() : background);
            setHorizontalAlignment(column == 0 ? SwingConstants.LEFT : SwingConstants.CENTER);
            return c;
        }
    }

    // ========================================================================
    //  MAIN
    // ========================================================================

    public static void main(String[] args) {
        // Prefer the Nimbus look-and-feel for a cleaner, more modern
        // appearance; silently fall back to the default L&F if unavailable.
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // Fall back to the default look and feel; not a fatal error.
        }

        SwingUtilities.invokeLater(() -> new GroceryListOptimizer().setVisible(true));
    }
}

// ============================================================================
//  DOMAIN MODEL
// ============================================================================

/**
 * Interface implemented by any GroceryItem that can spoil. Notice that only
 * Produce and Dairy implement this -- Pantry items are shelf-stable and
 * intentionally do NOT implement Perishable, so calling code can use
 * "instanceof Perishable" to safely decide whether spoilage logic applies.
 */
interface Perishable {
    /**
     * @return the number of days remaining before this item spoils.
     *         0 or fewer means the item has already spoiled.
     */
    int getDaysUntilSpoiled();
}

/**
 * ABSTRACTION: GroceryItem defines the shared shape of every grocery item
 * (a name and a quantity) and forces every subclass to answer the question
 * "which aisle do you belong in?" via the abstract getAisleCategory()
 * method, without dictating how each subclass answers it.
 *
 * ENCAPSULATION: fields are private; all access goes through public
 * getters/setters.
 */
abstract class GroceryItem {

    private String name;
    private int quantity;

    public GroceryItem(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * POLYMORPHISM: each subclass overrides this to return its own aisle
     * string. The GUI uses this return value both to group items visually
     * and to decide where a new item belongs -- it never needs to know the
     * concrete subclass to do so.
     */
    public abstract String getAisleCategory();

    @Override
    public String toString() {
        return name + " (Qty: " + quantity + ")";
    }
}

/**
 * INHERITANCE: Produce extends GroceryItem, reusing its name/quantity
 * behavior while adding its own spoilage tracking.
 */
class Produce extends GroceryItem implements Perishable {

    // The shelf-life the item had WHEN IT WAS ADDED, plus the date it was
    // added. getDaysUntilSpoiled() derives the live remaining count from
    // these two values every time it's called, so the countdown advances
    // automatically as real (or simulated) days pass -- no polling/mutation
    // needed elsewhere in the app.
    private int initialDaysUntilSpoiled;
    private LocalDate dateAdded;

    public Produce(String name, int quantity, int daysUntilSpoiled) {
        this(name, quantity, daysUntilSpoiled, SimClock.today());
    }

    /**
     * Reconstruction constructor used when loading a saved item from disk:
     * lets the caller supply the ORIGINAL date the item was added, so the
     * spoilage countdown continues from where it left off instead of
     * resetting to full.
     */
    public Produce(String name, int quantity, int initialDaysUntilSpoiled, LocalDate dateAdded) {
        super(name, quantity);
        this.initialDaysUntilSpoiled = initialDaysUntilSpoiled;
        this.dateAdded = dateAdded;
    }

    public int getInitialDaysUntilSpoiled() {
        return initialDaysUntilSpoiled;
    }

    public LocalDate getDateAdded() {
        return dateAdded;
    }

    @Override
    public String getAisleCategory() {
        return "Produce Aisle";
    }

    @Override
    public int getDaysUntilSpoiled() {
        long daysElapsed = ChronoUnit.DAYS.between(dateAdded, SimClock.today());
        return (int) (initialDaysUntilSpoiled - daysElapsed);
    }

    /**
     * Resets the countdown: the item is treated as having exactly
     * {@code daysUntilSpoiled} days left starting today.
     */
    public void setDaysUntilSpoiled(int daysUntilSpoiled) {
        this.initialDaysUntilSpoiled = daysUntilSpoiled;
        this.dateAdded = SimClock.today();
    }
}

/**
 * INHERITANCE + INTERFACE: Dairy also extends GroceryItem and implements
 * Perishable, but returns a different aisle string than Produce -- another
 * example of polymorphism.
 */
class Dairy extends GroceryItem implements Perishable {

    private int initialDaysUntilSpoiled;
    private LocalDate dateAdded;

    public Dairy(String name, int quantity, int daysUntilSpoiled) {
        this(name, quantity, daysUntilSpoiled, SimClock.today());
    }

    /** See Produce's equivalent constructor: used when loading from a file. */
    public Dairy(String name, int quantity, int initialDaysUntilSpoiled, LocalDate dateAdded) {
        super(name, quantity);
        this.initialDaysUntilSpoiled = initialDaysUntilSpoiled;
        this.dateAdded = dateAdded;
    }

    public int getInitialDaysUntilSpoiled() {
        return initialDaysUntilSpoiled;
    }

    public LocalDate getDateAdded() {
        return dateAdded;
    }

    @Override
    public String getAisleCategory() {
        return "Dairy Aisle";
    }

    @Override
    public int getDaysUntilSpoiled() {
        long daysElapsed = ChronoUnit.DAYS.between(dateAdded, SimClock.today());
        return (int) (initialDaysUntilSpoiled - daysElapsed);
    }

    public void setDaysUntilSpoiled(int daysUntilSpoiled) {
        this.initialDaysUntilSpoiled = daysUntilSpoiled;
        this.dateAdded = SimClock.today();
    }
}

/**
 * INHERITANCE: Pantry extends GroceryItem but deliberately does NOT
 * implement Perishable -- shelf-stable goods (rice, canned beans, etc.)
 * don't spoil on a day-count basis, so it simply has no spoilage behavior.
 */
class Pantry extends GroceryItem {

    public Pantry(String name, int quantity) {
        super(name, quantity);
    }

    @Override
    public String getAisleCategory() {
        return "Pantry Aisle";
    }
}

/**
 * Supplies the "current date" used everywhere spoilage is calculated.
 * Normally this is just the real system date, so items genuinely spoil in
 * step with real calendar days while the countdown is derived live rather
 * than stored and manually decremented. The optional day-offset lets the
 * "Simulate Next Day" button fast-forward time for testing/demo purposes
 * without needing to wait for an actual day to pass.
 */
final class SimClock {

    private static int offsetDays = 0;

    private SimClock() {
        // Utility class; not instantiable.
    }

    public static LocalDate today() {
        return LocalDate.now().plusDays(offsetDays);
    }

    public static void advanceDay() {
        offsetDays++;
    }
}