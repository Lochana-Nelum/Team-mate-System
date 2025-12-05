import java.io.FileWriter;
import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static List<Participant> participants = new ArrayList<>();
    private static List<Team> teams = new ArrayList<>();
    private static CSVHandler csvHandler = new CSVHandler();
    private static SurveyManager surveyManager = new SurveyManager(scanner, csvHandler);

    public static void main(String[] args) {
        System.out.println("=".repeat(50));
        System.out.println("   TEAMMATE - Intelligent Team Formation");
        System.out.println("=".repeat(50));

        boolean running = true;
        while (running) {
            printMenu();
            String input = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1 -> loadCSV();
                    case 2 -> conductSurvey();
                    case 3 -> viewParticipants();
                    case 4 -> classifyParticipants();
                    case 5 -> formTeams();
                    case 6 -> showTeams();
                    case 7 -> generateReport();
                    case 8 -> saveTeams();
                    case 9 -> saveParticipants();
                    case 10 -> running = false;
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }

        System.out.println("Goodbye!");
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nMAIN MENU:");
        System.out.println("1. Load participants from CSV");
        System.out.println("2. Conduct new member survey");
        System.out.println("3. View current participants");
        System.out.println("4. Classify personality types");
        System.out.println("5. Form balanced teams");
        System.out.println("6. Show formed teams");
        System.out.println("7. Generate team report");
        System.out.println("8. Save teams to CSV");
        System.out.println("9. Save participants to CSV");
        System.out.println("10. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void loadCSV() {
        System.out.print("Enter CSV file path (default: participants.csv): ");
        String path = scanner.nextLine().trim();
        if (path.isEmpty()) path = "participants.csv";

        participants = csvHandler.loadParticipants(path);
    }

    private static void conductSurvey() {
        Participant p = surveyManager.conductSurvey();
        participants.add(p);

        System.out.print("Save to CSV? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();
        if (response.equals("y") || response.equals("yes")) {
            surveyManager.saveParticipantToCSV(p, "participants.csv");
        }
    }

    private static void viewParticipants() {
        if (participants.isEmpty()) {
            System.out.println("No participants loaded.");
            return;
        }

        System.out.println("\nCurrent Participants (" + participants.size() + "):");
        System.out.println("-".repeat(60));
        for (int i = 0; i < participants.size(); i++) {
            System.out.println((i+1) + ". " + participants.get(i));
        }
    }

    private static void classifyParticipants() {
        if (participants.isEmpty()) {
            System.out.println("Load participants first.");
            return;
        }
        csvHandler.classifyParticipants(participants);
    }

    private static void formTeams() {
        if (participants.isEmpty()) {
            System.out.println("Load participants first.");
            return;
        }

        System.out.print("Enter team size (3-10): ");
        try {
            int size = Integer.parseInt(scanner.nextLine().trim());
            TeamBuilder builder = new TeamBuilder(participants);
            teams = builder.formTeams(size);
            System.out.println("Formed " + teams.size() + " teams.");
        } catch (Exception e) {
            System.out.println("Invalid team size.");
        }
    }

    private static void showTeams() {
        if (teams.isEmpty()) {
            System.out.println("No teams formed yet.");
            return;
        }

        System.out.println("\nFormed Teams:");
        for (Team team : teams) {
            System.out.println(team);
        }
    }

    private static void generateReport() {
        ReportPrinter.printDetailedTeamReport(teams);
    }

    private static void saveTeams() {
        if (teams.isEmpty()) {
            System.out.println("No teams to save.");
            return;
        }

        System.out.print("Enter output file (default: teams_output.csv): ");
        String path = scanner.nextLine().trim();
        if (path.isEmpty()) path = "teams_output.csv";

        csvHandler.saveTeams(teams, path);
    }

    private static void saveParticipants() {
        if (participants.isEmpty()) {
            System.out.println("No participants to save.");
            return;
        }

        try (FileWriter writer = new FileWriter("participants_updated.csv")) {
            writer.write("ID,Name,Email,PreferredGame,SkillLevel,PreferredRole,PersonalityScore,PersonalityType\n");

            for (Participant p : participants) {
                writer.write(p.getId() + "," +
                        p.getName() + "," +
                        p.getEmail() + "," +
                        p.getInterest() + "," +
                        p.getSkillLevel() + "," +
                        p.getRole() + "," +
                        p.getScaledScore() + "," +
                        p.getPersonalityType() + "\n");
            }

            System.out.println("Saved " + participants.size() + " participants to participants_updated.csv");

        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }
}