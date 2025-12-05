import java.util.Scanner;
import java.io.*;

public class SurveyManager {
    private Scanner scanner;
    private CSVHandler csvHandler;

    public SurveyManager(Scanner scanner, CSVHandler csvHandler) {
        this.scanner = scanner;
        this.csvHandler = csvHandler;
    }

    public Participant conductSurvey() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("    NEW MEMBER SURVEY");
        System.out.println("=".repeat(40));

        // Generate ID
        String id = "P" + String.format("%03d", (int)(Math.random() * 1000));

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        String interest = selectGameInterest();
        String role = selectRole();

        int skillLevel = getSkillLevel();

        System.out.println("\n=== PERSONALITY QUESTIONS ===");
        System.out.println("Rate 1-5 (1=Strongly Disagree, 5=Strongly Agree)");

        int q1 = askQuestion("I enjoy taking the lead and guiding others during group activities.");
        int q2 = askQuestion("I prefer analyzing situations and coming up with strategic solutions.");
        int q3 = askQuestion("I work well with others and enjoy collaborative teamwork.");
        int q4 = askQuestion("I am calm under pressure and can help maintain team morale.");
        int q5 = askQuestion("I like making quick decisions and adapting in dynamic situations.");

        // Create participant
        Participant participant = new Participant(id, name, email,
                q1, q2, q3, q4, q5,
                interest, role, skillLevel);

        // Calculate and set personality
        PersonalityClassifier classifier = new PersonalityClassifier();
        int total = q1 + q2 + q3 + q4 + q5;
        int scaled = total * 4;
        String personality = classifier.getPersonalityType(scaled);

        participant.setTotalScore(total);
        participant.setScaledScore(scaled);
        participant.setPersonalityType(personality);

        // Show results
        System.out.println("\n" + "=".repeat(40));
        System.out.println("SURVEY COMPLETE!");
        System.out.println("Your ID: " + id);
        System.out.println("Personality Score: " + scaled + "/100");
        System.out.println("Personality Type: " + personality);
        System.out.println("=".repeat(40));

        return participant;
    }

    private String selectGameInterest() {
        System.out.println("\nSelect your game:");
        System.out.println("1. Chess    2. FIFA    3. Basketball");
        System.out.println("4. CS:GO    5. DOTA 2  6. Valorant");
        System.out.print("Choice (1-6): ");

        int choice = getIntInput(1, 6);
        switch(choice) {
            case 1: return "Chess";
            case 2: return "FIFA";
            case 3: return "Basketball";
            case 4: return "CS:GO";
            case 5: return "DOTA 2";
            case 6: return "Valorant";
            default: return "Other";
        }
    }

    private String selectRole() {
        System.out.println("\nSelect your role:");
        System.out.println("1. Strategist  2. Attacker  3. Defender");
        System.out.println("4. Supporter   5. Coordinator");
        System.out.print("Choice (1-5): ");

        int choice = getIntInput(1, 5);
        switch(choice) {
            case 1: return "Strategist";
            case 2: return "Attacker";
            case 3: return "Defender";
            case 4: return "Supporter";
            case 5: return "Coordinator";
            default: return "All-rounder";
        }
    }

    private int getSkillLevel() {
        System.out.print("\nEnter your skill level (1-10): ");
        return getIntInput(1, 10);
    }

    private int askQuestion(String question) {
        System.out.println("\n" + question);
        System.out.print("Rating (1-5): ");
        return getIntInput(1, 5);
    }

    private int getIntInput(int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.print("Please enter between " + min + " and " + max + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    public void saveParticipantToCSV(Participant p, String filePath) {
        try (FileWriter writer = new FileWriter(filePath, true)) {
            File file = new File(filePath);
            if (!file.exists() || file.length() == 0) {
                writer.write("ID,Name,Email,PreferredGame,SkillLevel,PreferredRole,PersonalityScore,PersonalityType\n");
            }

            writer.write(p.getId() + "," +
                    p.getName() + "," +
                    p.getEmail() + "," +
                    p.getInterest() + "," +
                    p.getSkillLevel() + "," +
                    p.getRole() + "," +
                    p.getScaledScore() + "," +
                    p.getPersonalityType() + "\n");

            System.out.println(" Saved to: " + filePath);

        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }
}