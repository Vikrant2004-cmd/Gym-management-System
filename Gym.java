package gymmanagement;

public class Gym {

   
    private String    gymName;
    private Member[]  members;    
    private Trainer[] trainers;   
    private int       memberCount;
    private int       trainerCount;

   
    private final int MAX_MEMBERS  = 100;
    private final int MAX_TRAINERS = 20;

    
    private static int totalGyms = 0;

    public static class GymStats {

        private String gymName;

        public GymStats(String gymName) {
            this.gymName = gymName;
        }

        public void displayStats(int members, int trainers, int totalPersons) {
            System.out.println("\n╔══════════════════════════════╗");
            System.out.println("║       GYM STATISTICS         ║");
            System.out.println("╠══════════════════════════════╣");
            System.out.printf ("║  Gym Name    : %-14s║%n", gymName);
            System.out.printf ("║  Members     : %-14d║%n", members);
            System.out.printf ("║  Trainers    : %-14d║%n", trainers);
            System.out.printf ("║  Total Gyms  : %-14d║%n", totalGyms);
            System.out.printf ("║  Total Persons: %-13d║%n", totalPersons);
            System.out.println("╚══════════════════════════════╝");
        }
    }
    
    public Gym(String gymName) {
        this.gymName      = gymName;
        this.members      = new Member[MAX_MEMBERS];
        this.trainers     = new Trainer[MAX_TRAINERS];
        this.memberCount  = 0;
        this.trainerCount = 0;
        totalGyms++;    
        System.out.println("Gym created: " + this.gymName);
    }
    public static int getTotalGyms() { return totalGyms; }
    public void addMember(Member m) throws GymException {
        if (memberCount >= MAX_MEMBERS) {
            throw new GymException("Gym is full! Cannot add more members.", 101);
        }
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getPhone().equals(m.getPhone())) {  
                throw new GymException("A member with phone " + m.getPhone() + " already exists!", 102);
            }
        }
        members[memberCount++] = m;
    }
    public void addTrainer(Trainer t) throws GymException {
        if (trainerCount >= MAX_TRAINERS) {
            throw new GymException("Maximum trainers reached.", 103);
        }
        trainers[trainerCount++] = t;
    }

    public void viewAllMembers() {
        if (memberCount == 0) {
            System.out.println("  No members registered yet.");
            return;
        }
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║                  ALL MEMBERS                         ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
        for (int i = 0; i < memberCount; i++) {
            members[i].displayInfo();      
            System.out.println();
        }
    }

    public void viewAllTrainers() {
        if (trainerCount == 0) {
            System.out.println("  No trainers registered yet.");
            return;
        }
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║                  ALL TRAINERS                        ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
        for (int i = 0; i < trainerCount; i++) {
           
            trainers[i].displayWithHeader("Trainer " + (i + 1));
            System.out.println();
        }
    }

    public void assignTrainer(String memberName, String trainerName) throws GymException {
        Member  foundMember  = findMemberByName(memberName);
        Trainer foundTrainer = findTrainerByName(trainerName);

        if (foundMember == null) {
            throw new GymException("Member not found: " + memberName, 201);
        }
        if (foundTrainer == null) {
            throw new GymException("Trainer not found: " + trainerName, 202);
        }

        foundMember.setTrainerAssigned(trainerName);
        foundTrainer.assignMember(memberName);
        System.out.println("  Success: Trainer '" + trainerName + "' assigned to Member '" + memberName + "'");
    }

    public void processPayment(String memberName, double amount) throws GymException {
        Member m = findMemberByName(memberName);
        if (m == null) {
            throw new GymException("Member not found: " + memberName, 203);
        }
        boolean ok = m.processPayment(amount);
        if (ok) {
            System.out.printf("  Payment of Rs.%.2f received from %s%n", amount, memberName);
            System.out.printf("  Remaining Due: Rs.%.2f%n", m.getTotalDue());
        }
    }
    public void runPaymentCheckerThread() {
        if (memberCount == 0) {
            System.out.println("  No members to check.");
            return;
        }
        System.out.println("\n  Starting background Payment Checker Thread...");

        PaymentCheckerThread checker = new PaymentCheckerThread(members, memberCount);

        Thread thread = new Thread(checker, "PaymentChecker-Thread");

        thread.setPriority(Thread.MIN_PRIORITY);
        System.out.println("  Thread Priority set to: MIN (" + Thread.MIN_PRIORITY + ")");

        thread.start();

        try {
            thread.join();  
        } catch (InterruptedException e) {
            System.out.println("  Main thread interrupted: " + e.getMessage());
        }
    }

    public void saveDataToFile() {
        FileHandler.saveMembers(members, memberCount);
        FileHandler.saveTrainers(trainers, trainerCount);
    }

    public void loadDataFromFile() {
        FileHandler.loadAndDisplayMembers();
    }
    public void displayStats() {
        GymStats stats = new GymStats(gymName);
        stats.displayStats(memberCount, trainerCount, Person.getTotalPersons());
    }

    private Member findMemberByName(String name) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getName().equalsIgnoreCase(name)) {
                return members[i];
            }
        }
        return null;
    }

    private Trainer findTrainerByName(String name) {
        for (int i = 0; i < trainerCount; i++) {
            if (trainers[i].getName().equalsIgnoreCase(name)) {
                return trainers[i];
            }
        }
        return null;
    }

    public String getGymName()    { return gymName; }
    public int    getMemberCount(){ return memberCount; }
    public int    getTrainerCount(){ return trainerCount; }
}
