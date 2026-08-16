package Application;

//ReliefAsset.java
public abstract class ReliefAsset {
 private String assetId;
 private String name;
 private boolean isAvailable;

 public ReliefAsset(String assetId, String name) {
     this.assetId = assetId;
     this.name = name;
     this.isAvailable = true;
 }

 // Abstract method to be overridden by subclasses (Polymorphism)
 public abstract double calculateDeploymentTime(double distanceInKm);

 // Encapsulation (Getters and Setters)
 public String getAssetId() { return assetId; }
 public void setAssetId(String assetId) { this.assetId = assetId; }
 
 public String getName() { return name; }
 public void setName(String name) { this.name = name; }
 
 public boolean isAvailable() { return isAvailable; }
 public void setAvailable(boolean available) { isAvailable = available; }
}