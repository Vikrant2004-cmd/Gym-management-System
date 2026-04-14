package gymmanagement;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class FileHandler {

    private static final String MEMBERS_FILE  = "gym_members.txt";
    private static final String TRAINERS_FILE = "gym_trainers.txt";

    
    public static void saveMembers(Member[] members, int count) {

        try {
            FileWriter   fw = new FileWriter(MEMBERS_FILE);
            BufferedWriter bw = new BufferedWriter(fw);   

            bw.write("=== GYM MEMBERS DATA ===\n");
            bw.write("ID,Name,Age,Phone,Plan,Paid,Due,Trainer\n");
            bw.write("-------------------------------------------\n");
            for (int i = 0; i < count; i++) {
                bw.write(members[i].toFileString());
                bw.newLine(); 
            }

            bw.write("-------------------------------------------\n");
            bw.write("Total Members: " + count + "\n");

            bw.close();  
            fw.close();
            System.out.println("  [File] Member data saved to: " + MEMBERS_FILE);

        } catch (IOException e) {            
            System.out.println("  [File Error] Could not save members: " + e.getMessage());
        }
    }

    public static void loadAndDisplayMembers() {
        try {
            FileReader   fr = new FileReader(MEMBERS_FILE);   
            BufferedReader br = new BufferedReader(fr);      

            String line;
            System.out.println("\n  [File] Reading from: " + MEMBERS_FILE);
            System.out.println("  ==========================================");
            while ((line = br.readLine()) != null) {
                System.out.println("  " + line);
            }

            System.out.println("  ==========================================");
            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("  [File Error] Could not read file: " + e.getMessage());
            System.out.println("  Tip: Save members first (Option 8) before loading.");
        }
    }

    public static void saveTrainers(Trainer[] trainers, int count) {
        try {
            FileWriter fw = new FileWriter(TRAINERS_FILE);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("=== GYM TRAINERS DATA ===\n");
            bw.write("ID,Name,Age,Phone,Specialization,MembersCount\n");
            bw.write("-------------------------------------------\n");

            for (int i = 0; i < count; i++) {
                bw.write(trainers[i].getTrainerId() + "," +
                         trainers[i].getName()      + "," +
                         trainers[i].getAge()       + "," +
                         trainers[i].getPhone()     + "," +
                         trainers[i].getSpecialization() + "," +
                         trainers[i].getAssignedCount());
                bw.newLine();
            }

            bw.close();
            fw.close();
            System.out.println("  [File] Trainer data saved to: " + TRAINERS_FILE);

        } catch (IOException e) {
            System.out.println("  [File Error] Could not save trainers: " + e.getMessage());
        }
    }
}
