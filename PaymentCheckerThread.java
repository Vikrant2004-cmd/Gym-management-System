package gymmanagement;
public class PaymentCheckerThread implements Runnable {
    private Member[] members;
    private int      memberCount;
    private volatile boolean active;
    public PaymentCheckerThread(Member[] members, int memberCount) {
        this.members     = members;
        this.memberCount = memberCount;
        this.active      = true;
    }
    public synchronized void checkAllPayments() {
        System.out.println("\n  [Thread: " + Thread.currentThread().getName() + "] Scanning payments...");

        int pendingCount = 0;
        double totalOutstanding = 0.0;
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getTotalDue() > 0) {
                System.out.printf("  [PENDING]  %-20s | Plan: %-10s | Due: Rs.%.2f%n",
                    members[i].getName(),
                    members[i].getMembershipPlan(),
                    members[i].getTotalDue());
                pendingCount++;
                totalOutstanding += members[i].getTotalDue();
            } else {
                System.out.printf("  [CLEAR]    %-20s | Fully Paid%n",
                    members[i].getName());
            }
        }

        System.out.println("  -----------------------------------------");
        System.out.println("  Pending Payments  : " + pendingCount);
        System.out.printf ("  Total Outstanding : Rs.%.2f%n", totalOutstanding);
        System.out.println("  Scan Complete.");
    }
    @Override
    public void run() {
        if (!active) return;

        System.out.println("\n  [Thread Started] " + Thread.currentThread().getName());
        System.out.println("  Thread Priority: " + Thread.currentThread().getPriority());
        try {
            Thread.sleep(300); 
        } catch (InterruptedException e) {
            System.out.println("  [Thread] Interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        }

        checkAllPayments(); 
        System.out.println("  [Thread Finished] " + Thread.currentThread().getName());
    }
}
