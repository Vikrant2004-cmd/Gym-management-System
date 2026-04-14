package gymmanagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║      GYM MANAGEMENT SYSTEM               ║");
        System.out.println("║      OOP Lab Project - Java              ║");
        System.out.println("╚══════════════════════════════════════════╝");

        if (args.length > 0) {
            String adminName = args[0].toUpperCase();
            System.out.println("Welcome, Admin: " + adminName + " (arg length: " + args[0].length() + ")");
        } else {
            System.out.println("Welcome! (Tip: Run with your name as argument: java Main YourName)");
        }
        Scanner scanner = new Scanner(System.in);

        Gym gym = new Gym("FitZone Gym");
        try {
            gym.addTrainer(new Trainer("Rohit Sharma", 30, "9812345678", "Cardio & HIIT"));
            gym.addTrainer(new Trainer("Priya Singh",  27, "9898989898", "Strength Training"));
            System.out.println("Default trainers loaded.\n");
        } catch (GymException e) {
            System.out.println("Startup error: " + e.getMessage());
        }
        boolean running = true;
        int     choice  = 0;

        while (running) {
            printMenu();
            System.out.print("Enter choice: ");
            String input = scanner.nextLine().trim();
            try {
                choice = Integer.parseInt(input);   
            } catch (NumberFormatException e) {
                System.out.println("  [Error] Please enter a valid number!\n");
                continue; 
            }

            switch (choice) {

                case 1: 
                    addMemberMenu(scanner, gym, false);
                    break;

                case 2: 
                    addMemberMenu(scanner, gym, true);
                    break;

                case 3: 
                    gym.viewAllMembers();
                    break;

                case 4: 
                    gym.viewAllTrainers();
                    break;

                case 5:
                    assignTrainerMenu(scanner, gym);
                    break;

                case 6: 
                    MembershipPlan.displayPlans();
                    System.out.print("  See weekly schedule for a plan? (yes/no): ");
                    String ans = scanner.nextLine().trim();
                
                    if (ans.equalsIgnoreCase("yes")) {
                        System.out.print("  Enter Plan (Basic/Standard/Premium): ");
                        String pln = scanner.nextLine().trim();
                        MembershipPlan.displayWeeklySchedule(pln); 
                    }
                    break;

                case 7: 
                    processPaymentMenu(scanner, gym);
                    break;

                case 8: 
                    gym.runPaymentCheckerThread();
                    break;

                case 9: 
                    gym.saveDataToFile();
                    break;

                case 10: 
                    gym.loadDataFromFile();
                    break;

                case 11:
                    gym.displayStats();
                    break;

                case 12:
                    demonstrateGarbageCollection();
                    break;

                case 13:
                    demonstrateInheritance();
                    break;

                case 0: 
                    System.out.println("\n  Saving all data before exit...");
                    gym.saveDataToFile();
                    System.out.println("  Goodbye! Come back stronger! 💪");
                    running = false;  
                    break;

                default:
                    System.out.println("  Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    
    static void printMenu() {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("           MAIN MENU");
        System.out.println("══════════════════════════════════════");
        System.out.println(" 1.  Add Member (Normal)");
        System.out.println(" 2.  Add Member (Premium - Multilevel Inheritance Demo)");
        System.out.println(" 3.  View All Members");
        System.out.println(" 4.  View All Trainers");
        System.out.println(" 5.  Assign Trainer to Member");
        System.out.println(" 6.  Membership Plans & Weekly Schedule (2D Array)");
        System.out.println(" 7.  Process Payment");
        System.out.println(" 8.  Run Payment Checker Thread (Multithreading)");
        System.out.println(" 9.  Save Data to File (FileWriter)");
        System.out.println(" 10. Load Data from File (FileReader)");
        System.out.println(" 11. Gym Statistics (Nested Class)");
        System.out.println(" 12. Garbage Collection Demo");
        System.out.println(" 13. Inheritance & Polymorphism Demo");
        System.out.println(" 0.  Exit");
        System.out.println("══════════════════════════════════════");
    }


    static void addMemberMenu(Scanner scanner, Gym gym, boolean isPremium) {

        System.out.println(isPremium ? "\n-- Add PREMIUM Member --" : "\n-- Add Normal Member --");

        
        System.out.print("  Name  : ");
        String name = scanner.nextLine().trim();

        System.out.print("  Age   : ");
        int age = 0;
        try {
            age = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  [Error] Invalid age.");
            return;
        }

        System.out.print("  Phone : ");
        String phone = scanner.nextLine().trim();

        
        if (name.isEmpty() || phone.isEmpty()) {
            System.out.println("  [Error] Name and phone cannot be empty.");
            return;
        }

        
        if (phone.length() != 10) {
            System.out.println("  [Warning] Phone should be 10 digits.");
        }

        try {
            if (isPremium) {
                
                System.out.print("  Personal Trainer Name: ");
                String pt = scanner.nextLine().trim();

                
                PremiumMember pm = new PremiumMember(name, age, phone, pt);
                gym.addMember(pm);
                System.out.println("  Premium Member added: " + pm.getName());
                System.out.printf("  Discounted Fee: Rs.%.2f (10%% off)%n", pm.calculateFee());
                System.out.println("  Guest Passes: " + pm.getFreeGuestPasses());

            } else {
        
                MembershipPlan.displayPlans();
                System.out.print("  Plan (Basic/Standard/Premium): ");
                String plan = scanner.nextLine().trim();
                if (!MembershipPlan.isValidPlan(plan)) {
                    System.out.println("  [Error] Invalid plan. Choose Basic, Standard, or Premium.");
                    return;
                }
                Member m = new Member(name, age, phone, plan);
                gym.addMember(m);
                System.out.println("  Member added: " + m.getName() +
                                   " | Fee: Rs." + m.calculateFee());
            }

        } catch (GymException e) {
            System.out.println("  [GymException] " + e.getMessage() +
                               " (Code: " + e.getErrorCode() + ")");
        }
    }
    static void assignTrainerMenu(Scanner scanner, Gym gym) {
        System.out.println("\n-- Assign Trainer --");
        System.out.print("  Member Name  : ");
        String memberName = scanner.nextLine().trim();
        System.out.print("  Trainer Name : ");
        String trainerName = scanner.nextLine().trim();
        try {
            gym.assignTrainer(memberName, trainerName);
        } catch (GymException e) {
            System.out.println("  [GymException] " + e.getMessage());
        }
    }
    static void processPaymentMenu(Scanner scanner, Gym gym) {
        System.out.println("\n-- Process Payment --");
        System.out.print("  Member Name    : ");
        String name = scanner.nextLine().trim();
        System.out.print("  Amount (Rs.)   : ");
        double amount = 0.0;
        try {
            amount = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  [Error] Invalid amount.");
            return;
        }
        if (amount <= 0) {
            System.out.println("  [Error] Amount must be greater than 0.");
            return;
        }

        try {
            gym.processPayment(name, amount);
        } catch (GymException e) {
            System.out.println("  [GymException] " + e.getMessage());
        }
    }
    static void demonstrateGarbageCollection() {
        System.out.println("\n-- Garbage Collection Demo --");
        System.out.println("  Creating 3 temporary Member objects...");
        for (int i = 1; i <= 3; i++) {
            Member temp = new Member("TempUser" + i, 20 + i, "00000" + i, MembershipPlan.BASIC);
            System.out.println("  Created: " + temp.getName());
            
        }

        System.out.println("  Objects now out of scope. Requesting GC...");

        System.gc();
        System.runFinalization();
        try {
            Thread.sleep(600);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("  [Note] GC runs at JVM's discretion.");
        System.out.println("  [Note] 'finalize()' messages above (if any) confirm GC ran.");
        System.out.println("  Current Total Persons: " + Person.getTotalPersons());
    }

    static void demonstrateInheritance() {
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║     INHERITANCE & POLYMORPHISM DEMO              ║");
        System.out.println("╚══════════════════════════════════════════════════╝");

        System.out.println("\n  1) HIERARCHICAL INHERITANCE:");
        System.out.println("     Person  <── Member    (Member IS-A Person)");
        System.out.println("     Person  <── Trainer   (Trainer IS-A Person)");
        Person p1 = new Member("Alice",  25, "9000000001", MembershipPlan.STANDARD);
        Person p2 = new Trainer("Bob",   32, "9000000002", "Yoga");

        System.out.println("\n  Calling getDetails() via Person reference (Polymorphism):");
        System.out.println("  Member  -> " + p1.getDetails());   
        System.out.println("  Trainer -> " + p2.getDetails());   

        System.out.println("\n  2) MULTILEVEL INHERITANCE:");
        System.out.println("     Person  <── Member  <── PremiumMember");

        PremiumMember pm = new PremiumMember("Charlie", 28, "9000000003", "Trainer-X");
        System.out.println("\n  PremiumMember.getDetails():");
        System.out.println("  " + pm.getDetails());

        System.out.printf("%n  Standard fee: Rs.%.2f | Premium (discounted) fee: Rs.%.2f%n",
                MembershipPlan.getPlanPrice(MembershipPlan.PREMIUM),
                pm.calculateFee());

        System.out.println("\n  3) INTERFACE (Payable) used with Member:");
        Payable payable = (Member) p1;   
        System.out.println("  Calculated Fee via Payable ref: Rs." + payable.calculateFee());
        payable.printPaymentStatus(((Member) p1).getTotalDue());

        System.out.println("\n  4) INTERFACE (Displayable) used with Trainer:");
        Displayable disp = (Trainer) p2;
        disp.displayWithHeader("Trainer Demo");  
    }
}
