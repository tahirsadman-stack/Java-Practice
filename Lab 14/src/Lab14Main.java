import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

// 1. Custom Exceptions
class UnauthorizedModelException extends Exception {
    public UnauthorizedModelException(String message) {
        super(message); // Passes the message to the Exception superclass
    }
}

class UnapprovedItemException extends Exception {
    public UnapprovedItemException(String message) {
        super(message);
    }
}

// 2. Base Showroom Class
class Showroom {
    protected String name;
    protected String location;
    protected double rent; // Monthly rent

    public Showroom(String name, String location, double rent) {
        this.name = name;
        this.location = location;
        this.rent = rent;
    }

    public double calculateYearlyRent() {
        return rent * 12; // Annual rent
    }

    public void displayInfo() {
        System.out.println("Showroom: " + name);
        System.out.println("Location: " + location);
        System.out.println("Base Yearly Rent: $" + calculateYearlyRent());
    }
}

// 3. Automobile Showroom
class AutomobileShowroom extends Showroom {
    private String carBrand;
    private ArrayList<String> carModels;

    // Authorized models mapped by brand
    private final List<String> toyotaAuth = Arrays.asList("2024 Camry", "2024 Corolla", "2024 GR Supra", "2023 Prius", "2023 GR86", "2023 Mirai");
    private final List<String> fordAuth = Arrays.asList("2023 Bronco", "2023 Bronco Sport", "2024 Expedition", "2024 Escape");
    private final List<String> mercedesAuth = Arrays.asList("E-Class Coupe", "EQS Sedan", "GLE Coupe", "C-Class Cabriolet");

    public AutomobileShowroom(String name, String location, double rent, String carBrand) {
        super(name, location, rent);
        this.carModels = new ArrayList<>();
        setCarBrand(carBrand);
    }

    public void setCarBrand(String carBrand) {
        this.carBrand = carBrand;
        this.carModels.clear(); // Clear existing models when brand changes
    }

    // Method with 'throws' indicating it can trigger our custom exception
    public void addModel(String model) throws UnauthorizedModelException {
        if (carModels.contains(model)) {
            System.out.println("Model already exists in the showroom.");
            return;
        }

        boolean isAuthorized = false;
        if (carBrand.equalsIgnoreCase("Toyota") && toyotaAuth.contains(model)) isAuthorized = true;
        else if (carBrand.equalsIgnoreCase("Ford") && fordAuth.contains(model)) isAuthorized = true;
        else if (carBrand.equalsIgnoreCase("Mercedes-Benz") && mercedesAuth.contains(model)) isAuthorized = true;

        if (isAuthorized) {
            carModels.add(model);
            System.out.println("Successfully added: " + model);
        } else {
            // Throwing the exception!
            throw new UnauthorizedModelException("Error: '" + model + "' is not an authorized " + carBrand + " model.");
        }
    }

    @Override
    public double calculateYearlyRent() {
        // Base rent + 500 for each model
        return super.calculateYearlyRent() + (500 * carModels.size());
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Car Brand: " + carBrand);
        System.out.println("Available Models: " + carModels);
        System.out.println("Total Yearly Rent (with model fees): $" + calculateYearlyRent());
        System.out.println("-------------------------------------------------");
    }
}

// 4. Main Tester for Exception Handling
public class Lab14Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        AutomobileShowroom autoRoom = new AutomobileShowroom("NSU Auto", "Dhaka", 5000, "Toyota");
        
        System.out.println("Adding cars to Toyota Showroom. Type 'exit' to stop.");
        while (true) {
            System.out.print("Enter a car model to add: ");
            String input = scanner.nextLine();
            
            if (input.equalsIgnoreCase("exit")) break;
            
            // Try-Catch block to safely handle the custom exception without crashing
            try {
                autoRoom.addModel(input);
            } catch (UnauthorizedModelException e) {
                // e.getMessage() grabs the custom string we passed into the exception constructor
                System.out.println(e.getMessage()); 
            }
        }
        
        System.out.println("\nFinal Showroom Status:");
        autoRoom.displayInfo();
        scanner.close();
    }
}