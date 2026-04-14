package gymmanagement;

public class Member extends Person implements Payable, Comparable<Member> {

    private int    memberId;
    private String membershipPlan;
    private double totalPaid;
    private double totalDue;
    private String trainerAssigned;
    private static int idCounter = 1;
    public Member(String name, int age, String phone, String membershipPlan) {
        super(name, age, phone);           
        this.memberId        = idCounter++;  
        this.membershipPlan  = membershipPlan;
        this.totalPaid       = 0.0;
        this.totalDue        = MembershipPlan.getPlanPrice(membershipPlan); 
        this.trainerAssigned = "Not Assigned";
    }

    
    public Member(String name, int age, String phone, String membershipPlan, String trainerName) {
        this(name, age, phone, membershipPlan); 
        this.trainerAssigned = trainerName;
    }

    
    @Override
    public String getDetails() {
        
        String planInfo = membershipPlan.toUpperCase();

        String status   = (totalDue <= 0) ? "PAID" : "PENDING";
        return "ID:"    + memberId        +
               " | "   + super.toString() +  
               " | Plan: " + planInfo    +
               " | Paid: Rs." + totalPaid +
               " | Due: Rs." + totalDue  +
               " | Status: " + status    +
               " | Trainer: " + trainerAssigned;
    }

    
    @Override
    public double calculateFee() {
        return MembershipPlan.getPlanPrice(membershipPlan);
    }

    @Override
    public boolean processPayment(double amount) {
    
        if (amount <= 0) {
            System.out.println("  [Error] Payment amount must be positive.");
            return false;
        }
        
        totalPaid += amount;
        totalDue  -= amount;
        if (totalDue < 0) totalDue = 0; 
        return true;
    }

    
    @Override
    public int compareTo(Member other) {
        
        return this.getName().compareTo(other.getName());
    }

    
    public void displayInfo() {
        System.out.println(getDetails());
        printPaymentStatus(totalDue);    
    }

    
    public void displayInfo(boolean brief) {
        if (brief) {
            System.out.printf("  [%d] %-20s | %-10s | Due: Rs.%.2f%n",
                memberId, getName(), membershipPlan, totalDue);
        } else {
            displayInfo();
        }
    }

    
    public int    getMemberId()                  { return memberId; }
    public String getMembershipPlan()            { return membershipPlan; }
    public void   setMembershipPlan(String plan) { this.membershipPlan = plan; }
    public double getTotalPaid()                 { return totalPaid; }
    public double getTotalDue()                  { return totalDue; }
    public String getTrainerAssigned()           { return trainerAssigned; }
    public void   setTrainerAssigned(String t)   { this.trainerAssigned = t; }

    public String toFileString() {
        return memberId + "," + getName() + "," + getAge() + "," +
               getPhone() + "," + membershipPlan + "," +
               totalPaid  + "," + totalDue + "," + trainerAssigned;
    }
    public static void resetCounter() {
        idCounter = 1;
    }
}
