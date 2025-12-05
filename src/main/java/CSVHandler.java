import java.io.*;
import java.util.*;

public class CSVHandler {

    private String safeGet(String[] arr, int index) {
        if (index < 0 || index >= arr.length) return "";
        return (arr[index] == null) ? "" : arr[index].trim();
    }

    public List<Participant> loadParticipants(String filePath) {
        List<Participant> participants = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",", -1);

                if (data.length < 8) {
                    System.out.println("⚠ Skipping invalid row: " + line);
                    continue;
                }

                String id = safeGet(data, 0);
                String name = safeGet(data, 1);
                String email = safeGet(data, 2);
                String interest = safeGet(data, 3);

                int skill = 5;
                try { skill = Integer.parseInt(safeGet(data, 4)); }
                catch (Exception e) { skill = 5; }

                String role = safeGet(data, 5);

                int personalityScore = 75;
                try { personalityScore = Integer.parseInt(safeGet(data, 6)); }
                catch (Exception e) { personalityScore = 75; }

                String personalityType = safeGet(data, 7);

                // Create participant with default Q scores
                Participant p = new Participant(id, name, email, interest, role, skill);
                p.setScaledScore(personalityScore);
                p.setPersonalityType(personalityType);

                participants.add(p);
            }

            System.out.println("Loaded " + participants.size() + " participants from: " + filePath);

        } catch (Exception e) {
            System.out.println(" Error loading CSV: " + e.getMessage());
        }

        return participants;
    }

    public void classifyParticipants(List<Participant> participants) {
        PersonalityClassifier classifier = new PersonalityClassifier();

        for (Participant p : participants) {
            if (p.getPersonalityType() != null &&
                    !p.getPersonalityType().equalsIgnoreCase("undefined")) {
                continue;
            }

            int total = classifier.calculateTotal(p.getQ1(), p.getQ2(), p.getQ3(),
                    p.getQ4(), p.getQ5());
            int scaled = classifier.calculateScaledScore(total);
            String type = classifier.getPersonalityType(scaled);

            p.setTotalScore(total);
            p.setScaledScore(scaled);
            p.setPersonalityType(type);
        }

        System.out.println("✅ Classification complete for " + participants.size() + " participants");
    }

    public void saveTeams(List<Team> teams, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("TeamID,MemberID,Name,Interest,Role,Skill,Score,Personality\n");

            for (Team team : teams) {
                for (Participant p : team.getMembers()) {
                    writer.write(team.getTeamID() + "," +
                            p.getId() + "," +
                            p.getName() + "," +
                            p.getInterest() + "," +
                            p.getRole() + "," +
                            p.getSkillLevel() + "," +
                            p.getScaledScore() + "," +
                            p.getPersonalityType() + "\n");
                }
            }

            System.out.println("✅ Saved " + teams.size() + " teams to: " + filePath);

        } catch (Exception e) {
            System.out.println("❌ Error saving teams: " + e.getMessage());
        }
    }
}