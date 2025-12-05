import java.util.*;

public class ReportPrinter {
    public static void printDetailedTeamReport(List<Team> teams) {
        if (teams == null || teams.isEmpty()) {
            System.out.println("No teams to report.");
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("                  TEAM ANALYTICS REPORT");
        System.out.println("=".repeat(60));

        for (Team team : teams) {
            System.out.println("\n" + team.getTeamID() +
                    " (Members: " + team.getMemberCount() +
                    ", Avg Skill: " + String.format("%.1f", team.getAverageSkill()) + ")");
            System.out.println("-".repeat(40));

            // Count statistics
            Map<String, Integer> roles = new HashMap<>();
            Map<String, Integer> games = new HashMap<>();
            Map<String, Integer> personalities = new HashMap<>();

            for (Participant p : team.getMembers()) {
                roles.put(p.getRole(), roles.getOrDefault(p.getRole(), 0) + 1);
                games.put(p.getInterest(), games.getOrDefault(p.getInterest(), 0) + 1);
                personalities.put(p.getPersonalityType(), personalities.getOrDefault(p.getPersonalityType(), 0) + 1);
            }

            System.out.println("Roles: " + roles);
            System.out.println("Games: " + games);
            System.out.println("Personalities: " + personalities);
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("Total Teams: " + teams.size());
        System.out.println("=".repeat(60));
    }
}