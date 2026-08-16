public class Main2 {
    public static void main(String[] args) {
        System.out.println("--- Testing HotelRoom ---");
        HotelRoom basicRoom = new HotelRoom("101", 1500.0, 2);
        basicRoom.displayInfo();
        System.out.println("Total Price for 3 days: " + basicRoom.calculateTotalPrice(3));
        
        System.out.println("\n--- Testing RegularHotelRoom ---");
        // Testing a room with both Wi-Fi and AC
        RegularHotelRoom premiumRoom = new RegularHotelRoom("205", 1500.0, 2, true, true);
        premiumRoom.displayInfo();
        System.out.println("Total Price for 3 days: " + premiumRoom.calculateTotalPrice(3));
    }
}