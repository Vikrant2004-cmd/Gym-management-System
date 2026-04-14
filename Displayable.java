package gymmanagement;

public interface Displayable {

    void displayInfo();
    
    default void displayWithHeader(String header) {
        System.out.println("\n--- " + header + " ---");
        displayInfo();
    }
}
