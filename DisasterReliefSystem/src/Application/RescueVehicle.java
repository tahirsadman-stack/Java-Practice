package Application;

public class RescueVehicle extends ReliefAsset implements Trackable {
    private double topSpeedKmh;
    private String currentLocation;

    public RescueVehicle(String assetId, String name, double topSpeedKmh, String startLocation) {
        super(assetId, name);
        this.topSpeedKmh = topSpeedKmh;
        this.currentLocation = startLocation;
    }

    @Override
    public double calculateDeploymentTime(double distanceInKm) {
        // Time = Distance / Speed + 0.5 hours prep time
        return (distanceInKm / topSpeedKmh) + 0.5;
    }

    @Override
    public String getCurrentLocation() {
        return this.currentLocation;
    }

    @Override
    public void updateLocation(String newLocation) {
        this.currentLocation = newLocation;
    }
    
    public double getTopSpeedKmh() { return topSpeedKmh; }
}