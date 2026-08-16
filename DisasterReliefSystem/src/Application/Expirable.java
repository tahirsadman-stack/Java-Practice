package Application;

public interface Expirable {
    boolean isExpired(String currentDate);
    String getExpiryDate();
}