package Application;

public class MedicalSupply extends ReliefAsset implements Expirable {
    private String expiryDate; // Format: YYYY-MM-DD
    private boolean requiresRefrigeration;

    public MedicalSupply(String assetId, String name, String expiryDate, boolean requiresRefrigeration) {
        super(assetId, name);
        this.expiryDate = expiryDate;
        this.requiresRefrigeration = requiresRefrigeration;
    }

    @Override
    public double calculateDeploymentTime(double distanceInKm) {
        // Flat 2-hour sorting and packaging time for medical supplies, regardless of distance
        return requiresRefrigeration ? 2.5 : 1.5; 
    }

    @Override
    public boolean isExpired(String currentDate) {
        // Simplified string comparison for YYYY-MM-DD
        return currentDate.compareTo(this.expiryDate) > 0;
    }

    @Override
    public String getExpiryDate() {
        return this.expiryDate;
    }
}