class HotelRoom {
    private String roomNumber;
    private double pricePerNight;
    private int numberOfBeds;

    // Constructors
    public HotelRoom() {}

    public HotelRoom(String roomNumber, double pricePerNight, int numberOfBeds) {
        this.roomNumber = roomNumber;
        this.pricePerNight = pricePerNight;
        this.numberOfBeds = numberOfBeds;
    }

    // Getters and Setters
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public double getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(double pricePerNight) { this.pricePerNight = pricePerNight; }

    public int getNumberOfBeds() { return numberOfBeds; }
    public void setNumberOfBeds(int numberOfBeds) { this.numberOfBeds = numberOfBeds; }

    // Methods
    public void displayInfo() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Price Per Night: " + pricePerNight);
        System.out.println("Number of Beds: " + numberOfBeds);
    }

    public double calculateTotalPrice(int days) {
        return pricePerNight * days;
    }
}