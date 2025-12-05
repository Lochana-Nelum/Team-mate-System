import java.util.*;

public class TeamBuilder {
    private List<Participant> participants;

    public TeamBuilder(List<Participant> participants) {
        this.participants = new ArrayList<>(participants);
    }

    public List<Team> formTeams(int teamSize) {
        if (teamSize < 3) teamSize = 3;
        if (teamSize > 10) teamSize = 10;

        List<Team> teams = new ArrayList<>();
        Collections.shuffle(participants);

        int numTeams = (int) Math.ceil((double) participants.size() / teamSize);

        // Create teams
        for (int i = 0; i < numTeams; i++) {
            teams.add(new Team("Team-" + (i + 1)));
        }

        // Distribute participants
        int teamIndex = 0;
        for (Participant p : participants) {
            Team currentTeam = teams.get(teamIndex % teams.size());
            currentTeam.addMember(p);
            teamIndex++;
        }

        return teams;
    }

    public List<Team> formTeamsParallel(int teamSize, int numThreads) {
        // Simple implementation - same as single-threaded for now
        System.out.println("⚠ Parallel processing not fully implemented, using single-threaded");
        return formTeams(teamSize);
    }
}