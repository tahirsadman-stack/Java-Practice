class RegularHotelRoom extends HotelRoom {
    private boolean hasWifi;
    private boolean hasAC;

    // Constructors
    public RegularHotelRoom() {
        super();
    }

    public RegularHotelRoom(String roomNumber, double pricePerNight, int numberOfBeds, boolean hasWifi, boolean hasAC) {
        super(roomNumber, pricePerNight, numberOfBeds);
        this.hasWifi = hasWifi;
        this.hasAC = hasAC;
    }

    // Getters
    public boolean getHasWifi() { return hasWifi; }
    public boolean getHasAC() { return hasAC; }

    // Overridden Methods
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Has Wi-Fi: " + (hasWifi ? "Yes" : "No"));
        System.out.println("Has AC: " + (hasAC ? "Yes" : "No"));
    }

    @Override
    public double calculateTotalPrice(int days) {
        double additionalChargePerNight = 0;
        
        if (hasWifi && hasAC) {
            additionalChargePerNight = 1000;
        } else if (hasWifi && !hasAC) {
            additionalChargePerNight = 300;
        } else if (!hasWifi && hasAC) {
            additionalChargePerNight = 700;
        }
        
        return (getPricePerNight() + additionalChargePerNight) * days;
    }
}