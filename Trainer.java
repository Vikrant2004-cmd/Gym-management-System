package gymmanagement;
public class Trainer extends Person implements Displayable {
    private int    trainerId;
    private String specialization;
    private String[] assignedMemberNames;  
    private int    assignedCount;
    private static int trainerIdCounter = 100;
    public Trainer(String name, int age, String phone, String specialization) {
        super(name, age, phone);         
        this.trainerId            = trainerIdCounter++;  
        this.specialization       = specialization;
        this.assignedMemberNames  = new String[20]; 
        this.assignedCount        = 0;
    }
    @Override
    public String getDetails() {
        return "Trainer ID: " + trainerId +
               " | " + super.toString() +   
               " | Specialization: " + specialization +
               " | Members Assigned: " + assignedCount;
    }
    @Override
    public void displayInfo() {
        System.out.println(getDetails());
        if (assignedCount > 0) {
            System.out.print("  Assigned Members: ");
            for (int i = 0; i < assignedCount; i++) {
                System.out.print(assignedMemberNames[i]);
                if (i < assignedCount - 1) System.out.print(", ");
            }
            System.out.println();
        } else {
            System.out.println("  No members assigned yet.");
        }
    }
    public boolean assignMember(String memberName) {
        if (assignedCount >= assignedMemberNames.length) {
            System.out.println("Trainer " + getName() + " has reached maximum capacity.");
            return false;
        }
        for (int i = 0; i < assignedCount; i++) {
            if (assignedMemberNames[i].equalsIgnoreCase(memberName)) {
                System.out.println(memberName + " is already assigned to " + getName());
                return false;
            }
        }
        assignedMemberNames[assignedCount++] = memberName; 
        return true;
    }
    public int    getTrainerId()       { return trainerId; }
    public String getSpecialization()  { return specialization; }
    public int    getAssignedCount()   { return assignedCount; }
}
