package Application;

//Volunteer.java
public class Volunteer {
 private String volunteerId;
 private String name;
 private boolean isDeployed;

 public Volunteer(String volunteerId, String name) {
     this.volunteerId = volunteerId;
     this.name = name;
     this.isDeployed = false;
 }

 public String getVolunteerId() { return volunteerId; }
 public String getName() { return name; }
 public boolean isDeployed() { return isDeployed; }
 public void setDeployed(boolean deployed) { isDeployed = deployed; }
}