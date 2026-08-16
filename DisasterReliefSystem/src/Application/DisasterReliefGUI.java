package Application;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Random;

public class DisasterReliefGUI extends JFrame {

    private DataManager dataManager;
    private DefaultListModel<String> sosListModel;
    private DefaultTableModel inventoryTableModel;

    public DisasterReliefGUI() {
        this.dataManager = new DataManager();
        this.dataManager.readSOSLogs("sos_logs.csv");
        this.sosListModel = new DefaultListModel<>();

        setTitle("Disaster Relief Coordination Matrix");
        setSize(1050, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabbedPane.setFocusable(false);

        tabbedPane.addTab(" Dispatch Hub ", createDispatchPanel());
        tabbedPane.addTab(" Asset Inventory ", createInventoryPanel());
        tabbedPane.addTab(" Live SOS Queue ", createSOSPanel());

        add(tabbedPane, BorderLayout.CENTER);
        startSOSAlertSimulator();
    }

    // --- Background Thread ---
    private void startSOSAlertSimulator() {
        Thread simulatorThread = new Thread(() -> {
            String[] regions = {"Downtown Flood Zone", "Highway 4", "Industrial Park", "Riverfront", "Uptown Suburbs"};
            Random random = new Random();

            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(18000); // New alert every 18 seconds
                    String loc = regions[random.nextInt(regions.length)];
                    int sev = random.nextInt(10) + 1;
                    String id = "V-" + (random.nextInt(9000) + 1000);
                    
                    dataManager.logSOSRequest(new Victim(id, loc, sev));

                    SwingUtilities.invokeLater(() -> {
                        sosListModel.add(0, "🚨 [URGENT] Severity " + sev + " | " + loc + " | Tracking ID: " + id);
                    });
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        simulatorThread.setDaemon(true);
        simulatorThread.start();
    }

    // --- Tab 1: Dispatch Hub ---
    private JPanel createDispatchPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(new EmptyBorder(40, 40, 40, 40)); 

        JLabel headerLabel = new JLabel("System Dispatch Control");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        panel.add(headerLabel, BorderLayout.NORTH);

        // Elegant Card Layout for controls
        JPanel cardPanel = new JPanel(new GridBagLayout());
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
            new EmptyBorder(30, 30, 30, 30)
        ));
        cardPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = createGbc(0, 0);
        
        JLabel instruction = new JLabel("<html>Determine required response type based on the active Priority Queue.<br>System will automatically route to the highest severity location.</html>");
        instruction.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        instruction.setForeground(Color.DARK_GRAY);
        gbc.gridwidth = 2;
        cardPanel.add(instruction, gbc);

        gbc.gridy++;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(30, 10, 10, 10);
        cardPanel.add(new JLabel("Required Asset Class:"), gbc);
        
        gbc.gridx++;
        JComboBox<String> assetDropdown = new JComboBox<>(new String[]{"RescueVehicle", "MedicalSupply"});
        assetDropdown.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cardPanel.add(assetDropdown, gbc);

        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JButton deployBtn = new JButton("Authorize Deployment");
        deployBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        deployBtn.setBackground(new Color(41, 128, 185));
        deployBtn.setForeground(Color.WHITE);
        deployBtn.setFocusPainted(false);
        
        deployBtn.addActionListener(e -> {
            try {
                String type = (String) assetDropdown.getSelectedItem();
                ReliefAsset deployed = dataManager.deployAsset(type);
                
                // Update table to show asset is deployed
                for (int i = 0; i < inventoryTableModel.getRowCount(); i++) {
                    if (inventoryTableModel.getValueAt(i, 1).equals(deployed.getAssetId())) {
                        inventoryTableModel.setValueAt("Deployed", i, 3);
                        break;
                    }
                }
                JOptionPane.showMessageDialog(this, "Deployment Authorized.\nAsset: " + deployed.getName() + " is en route.", "Dispatch Confirmed", JOptionPane.INFORMATION_MESSAGE);
            } catch (InsufficientResourceException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Critical: Resource Depleted", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        cardPanel.add(deployBtn, gbc);
        
        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT));
        centerWrapper.add(cardPanel);
        panel.add(centerWrapper, BorderLayout.CENTER);

        return panel;
    }

    // --- Tab 2: Inventory ---
    private JPanel createInventoryPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel headerLabel = new JLabel("Logistical Asset Inventory");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        panel.add(headerLabel, BorderLayout.NORTH);

        // Making the table strictly non-editable
        String[] columns = {"Asset Type", "Tracking ID", "Nomenclature", "Status"};
        inventoryTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        
        // Initial Mock Data
        inventoryTableModel.addRow(new Object[]{"RescueVehicle", "V-001", "Heavy Transport Truck", "Available"});
        inventoryTableModel.addRow(new Object[]{"MedicalSupply", "M-104", "Surgical Trauma Kit", "Available"});

        JTable table = new JTable(inventoryTableModel);
        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.setShowGrid(false); // Cleaner look
        table.setIntercellSpacing(new Dimension(0, 0));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        JButton addAssetBtn = new JButton("Register New Asset");
        JButton saveBtn = new JButton("Export to CSV");
        
        // Functional Add Asset Form
        addAssetBtn.addActionListener(e -> {
            JTextField idField = new JTextField(10);
            JTextField nameField = new JTextField(15);
            JComboBox<String> typeBox = new JComboBox<>(new String[]{"RescueVehicle", "MedicalSupply"});
            
            JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
            form.add(new JLabel("Asset Type:")); form.add(typeBox);
            form.add(new JLabel("Hardware ID:")); form.add(idField);
            form.add(new JLabel("Nomenclature:")); form.add(nameField);

            int result = JOptionPane.showConfirmDialog(this, form, "Register Asset", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if(result == JOptionPane.OK_OPTION && !idField.getText().trim().isEmpty()) {
                String type = (String) typeBox.getSelectedItem();
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                
                // Add to backend logic
                if(type.equals("RescueVehicle")) {
                    dataManager.addAsset(new RescueVehicle(id, name, 80.0, "HQ"));
                } else {
                    dataManager.addAsset(new MedicalSupply(id, name, "2027-12-31", false));
                }
                // Update UI Table
                inventoryTableModel.addRow(new Object[]{type, id, name, "Available"});
            }
        });

        saveBtn.addActionListener(e -> dataManager.saveInventoryState("inventory.csv"));
        
        controlPanel.add(addAssetBtn);
        controlPanel.add(saveBtn);
        panel.add(controlPanel, BorderLayout.SOUTH);

        return panel;
    }

    // --- Tab 3: SOS Panel ---
    private JPanel createSOSPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel headerLabel = new JLabel("Live Priority Matrix");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        panel.add(headerLabel, BorderLayout.NORTH);

        sosListModel.addElement("🛡️ [VERIFIED] Severity 9 | Downtown Flood Zone | Tracking ID: V-991");
        sosListModel.addElement("🛡️ [VERIFIED] Severity 5 | Highway 4 Blockage | Tracking ID: V-822");
        
        JList<String> sosList = new JList<>(sosListModel);
        sosList.setFont(new Font("Consolas", Font.PLAIN, 15)); // Monospaced for a terminal feel
        sosList.setFixedCellHeight(40);
        
        JScrollPane scrollPane = new JScrollPane(sosList);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Manual Override Entry"));
        
        JTextField locField = new JTextField(15);
        JTextField sevField = new JTextField(5);
        JButton logBtn = new JButton("Force Input");
        
        controlPanel.add(new JLabel("Zone:")); controlPanel.add(locField);
        controlPanel.add(new JLabel("Severity (1-10):")); controlPanel.add(sevField);
        controlPanel.add(logBtn);
        
        logBtn.addActionListener(e -> {
            try {
                int sev = Integer.parseInt(sevField.getText());
                String loc = locField.getText();
                String id = "M-" + (int)(Math.random() * 1000); 
                dataManager.logSOSRequest(new Victim(id, loc, sev));
                sosListModel.add(0, "⚠️ [MANUAL] Severity " + sev + " | " + loc + " | Tracking ID: " + id);
                locField.setText(""); sevField.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Entry parameters.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        panel.add(controlPanel, BorderLayout.SOUTH);
        return panel;
    }

    private GridBagConstraints createGbc(int x, int y) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = x; gbc.gridy = y;
        gbc.insets = new Insets(10, 10, 10, 10); 
        gbc.anchor = GridBagConstraints.WEST;
        return gbc;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            UIManager.put("Button.arc", 6);        
            UIManager.put("Component.arc", 6);     
            UIManager.put("TextComponent.arc", 6);
            UIManager.put("TabbedPane.showTabSeparators", true);
            UIManager.put("Panel.background", new Color(248, 249, 250)); // Very subtle off-white background
        } catch (Exception ex) {
            System.err.println("Failed to initialize FlatLaf.");
        }

        SwingUtilities.invokeLater(() -> {
            new DisasterReliefGUI().setVisible(true);
        });
    }
}