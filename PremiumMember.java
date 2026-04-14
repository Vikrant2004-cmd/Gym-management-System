package gymmanagement;
public class PremiumMember extends Member {     
    private String personalTrainerName;
    private int    freeGuestPasses;       
    private boolean spaAccess;

    
    public PremiumMember(String name, int age, String phone, String personalTrainer) {
        super(name, age, phone, MembershipPlan.PREMIUM);
        this.personalTrainerName = personalTrainer;
        this.freeGuestPasses     = 3;       
        this.spaAccess           = true;   
    }
    @Override
    public String getDetails() {
        return super.getDetails() +
               " | Personal Trainer: " + personalTrainerName +
               " | Guest Passes: "     + freeGuestPasses +
               " | Spa Access: "       + spaAccess;
    }
    @Override
    public double calculateFee() {
        double base     = super.calculateFee();
        double discount = base * 0.10;          
        return base - discount;
    }
    public void useGuestPass() {
        if (freeGuestPasses > 0) {
            freeGuestPasses--;
            System.out.println(getName() + " used a guest pass. Remaining: " + freeGuestPasses);
        } else {
            System.out.println("No guest passes remaining.");
        }
    }
    public String getPersonalTrainerName() { return personalTrainerName; }
    public int    getFreeGuestPasses()     { return freeGuestPasses; }
    public boolean hasSpaAccess()          { return spaAccess; }
}
