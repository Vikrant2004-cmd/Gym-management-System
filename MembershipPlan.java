package gymmanagement;

public final class MembershipPlan {    

    
    public static final String BASIC    = "Basic";
    public static final String STANDARD = "Standard";
    public static final String PREMIUM  = "Premium";

    
    public static final String[] PLAN_NAMES  = { BASIC, STANDARD, PREMIUM };
    public static final double[] PLAN_PRICES = { 1000.0, 2000.0, 3500.0 };
    public static final String[][] WEEKLY_SCHEDULE = {
        { "Cardio",    "Rest",     "Cardio",    "Rest",     "Cardio",    "Rest"     }, 
        { "Cardio",    "Weights",  "Yoga",      "Weights",  "Cardio",    "Stretch"  },
        { "HIIT",      "Weights",  "Swimming",  "Yoga",     "Boxing",    "Cycling"  }  
    };

    
    public static final String[] DAYS = { "Mon", "Tue", "Wed", "Thu", "Fri", "Sat" };
    public static double getPlanPrice(String planName) {
        for (int i = 0; i < PLAN_NAMES.length; i++) {
            if (PLAN_NAMES[i].equalsIgnoreCase(planName)) {
                return PLAN_PRICES[i];
            }
        }
        return 0.0;
    }
    public static void displayPlans() {
        System.out.println("\n========== Membership Plans ==========");
        System.out.printf("%-12s | %-15s%n", "Plan", "Monthly Fee");
        System.out.println("-------------------------------");
        for (int i = 0; i < PLAN_NAMES.length; i++) { 
            System.out.printf("%-12s | Rs. %-10.2f%n", PLAN_NAMES[i], PLAN_PRICES[i]);
        }
        System.out.println("======================================");
    }
    public static void displayWeeklySchedule(String planName) {
        int index = -1;
        for (int i = 0; i < PLAN_NAMES.length; i++) {
            if (PLAN_NAMES[i].equalsIgnoreCase(planName)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Plan not found.");
            return;
        }

        System.out.println("\n--- Weekly Schedule for " + PLAN_NAMES[index] + " Plan ---");
        for (int d = 0; d < DAYS.length; d++) {
            System.out.printf("%-5s : %s%n", DAYS[d], WEEKLY_SCHEDULE[index][d]);
        }
    }
    public static boolean isValidPlan(String planName) {
        for (String p : PLAN_NAMES) {
            if (p.equalsIgnoreCase(planName)) return true;
        }
        return false;
    }
}
