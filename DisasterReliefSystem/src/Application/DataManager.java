package Application;

//DataManager.java
import java.io.*;
import java.util.*;

public class DataManager {
 private PriorityQueue<Victim> sosQueue;
 private List<ReliefAsset> inventory;

 public DataManager() {
     // Priority queue automatically sorts using Victim.compareTo (severity 10 down to 1)
     this.sosQueue = new PriorityQueue<>();
     this.inventory = new ArrayList<>();
 }

 // --- Data Structure Management ---

 public void logSOSRequest(Victim victim) {
     sosQueue.offer(victim);
 }

 public void addAsset(ReliefAsset asset) {
     inventory.add(asset);
 }

 public ReliefAsset deployAsset(String assetType) throws InsufficientResourceException {
     for (ReliefAsset asset : inventory) {
         if (asset.isAvailable() && asset.getClass().getSimpleName().equalsIgnoreCase(assetType)) {
             asset.setAvailable(false);
             return asset;
         }
     }
     throw new InsufficientResourceException("No available " + assetType + " found in inventory.");
 }

 // --- File I/O Logic ---

 public void saveSOSLogs(String filename) {
     // try-with-resources automatically closes the writer
     try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
         writer.println("VictimID,Location,SeverityScore");
         // Iterating doesn't guarantee order, so we clone to a temp queue to poll in order
         PriorityQueue<Victim> tempQueue = new PriorityQueue<>(sosQueue);
         while (!tempQueue.isEmpty()) {
             Victim v = tempQueue.poll();
             writer.println(v.getVictimId() + "," + v.getLocation() + "," + v.getSeverityScore());
         }
         System.out.println("SOS Logs saved successfully.");
     } catch (IOException e) {
         System.err.println("Error saving SOS logs: " + e.getMessage());
     }
 }

 public void readSOSLogs(String filename) {
     try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
         String line;
         boolean headerSkipped = false;
         while ((line = reader.readLine()) != null) {
             if (!headerSkipped) {
                 headerSkipped = true;
                 continue;
             }
             String[] data = line.split(",");
             if (data.length == 3) {
                 String id = data[0].trim();
                 String loc = data[1].trim();
                 int severity = Integer.parseInt(data[2].trim());
                 sosQueue.offer(new Victim(id, loc, severity));
             }
         }
         System.out.println("SOS Logs loaded successfully.");
     } catch (FileNotFoundException e) {
         System.out.println("No existing SOS log found. Starting fresh.");
     } catch (IOException e) {
         System.err.println("Error reading SOS logs: " + e.getMessage());
     } catch (NumberFormatException e) {
         System.err.println("Data format error in CSV file.");
     }
 }

 public void saveInventoryState(String filename) {
     try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
         writer.println("Type,AssetID,Name,Available");
         for (ReliefAsset asset : inventory) {
             writer.println(asset.getClass().getSimpleName() + "," +
                     asset.getAssetId() + "," +
                     asset.getName() + "," +
                     asset.isAvailable());
         }
         System.out.println("Inventory saved successfully.");
     } catch (IOException e) {
         System.err.println("Error saving inventory: " + e.getMessage());
     }
 }
}