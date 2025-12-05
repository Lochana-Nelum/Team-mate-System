import java.util.*;

public class Team {
    private String teamID;
    private List<Participant> members;

    public Team(String teamID) {
        this.teamID = (teamID == null || teamID.trim().isEmpty()) ? "Team-Unknown" : teamID;
        this.members = new ArrayList<>();
    }

    public void addMember(Participant p) {
        if (p != null) members.add(p);
    }

    public List<Participant> getMembers() { return new ArrayList<>(members); }
    public String getTeamID() { return teamID; }
    public int getMemberCount() { return members.size(); }

    public int countPersonality(String type) {
        int count = 0;
        for (Participant p : members) {
            if (p.getPersonalityType() != null && p.getPersonalityType().equalsIgnoreCase(type)) {
                count++;
            }
        }
        return count;
    }

    public int countRole(String role) {
        int count = 0;
        for (Participant p : members) {
            if (p.getRole().equalsIgnoreCase(role)) count++;
        }
        return count;
    }

    public int countInterest(String interest) {
        int count = 0;
        for (Participant p : members) {
            if (p.getInterest().equalsIgnoreCase(interest)) count++;
        }
        return count;
    }

    public double getAverageSkill() {
        if (members.isEmpty()) return 0.0;
        double total = 0;
        for (Participant p : members) total += p.getSkillLevel();
        return total / members.size();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Team ").append(teamID).append(" (").append(members.size()).append(" members):\n");
        for (Participant p : members) {
            sb.append("  - ").append(p.toString()).append("\n");
        }
        return sb.toString();
    }
}