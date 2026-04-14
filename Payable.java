package gymmanagement;
public interface Payable {
    double calculateFee();               
    boolean processPayment(double amount);
    default void printPaymentStatus(double due) {
        if (due <= 0) {
            System.out.println("  [Payment Status] FULLY PAID");
        } else {
            System.out.println("  [Payment Status] PENDING - Rs." + due + " due");
        }
    }
}
