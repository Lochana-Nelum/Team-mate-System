import java.util.*;
import java.io.*;

public class Participant {
    private String id;
    private String name;
    private String email;
    private int q1, q2, q3, q4, q5;
    private String interest;
    private String role;
    private int skillLevel;
    private int totalScore;
    private int scaledScore;
    private String personalityType;

    public Participant(String id, String name, String email,
                       int q1, int q2, int q3, int q4, int q5,
                       String interest, String role, int skillLevel) {
        this.id = (id == null) ? "" : id;
        this.name = (name == null || name.trim().isEmpty()) ? "Unknown" : name;
        this.email = (email == null) ? "" : email;
        this.q1 = q1;
        this.q2 = q2;
        this.q3 = q3;
        this.q4 = q4;
        this.q5 = q5;
        this.interest = (interest == null) ? "None" : interest;
        this.role = (role == null) ? "None" : role;
        this.skillLevel = Math.max(1, Math.min(10, skillLevel));
        this.totalScore = q1 + q2 + q3 + q4 + q5;
        this.scaledScore = this.totalScore * 4;
        this.personalityType = null;
    }

    // Constructor without Q scores
    public Participant(String id, String name, String email,
                       String interest, String role, int skillLevel) {
        this(id, name, email, 3, 3, 3, 3, 3, interest, role, skillLevel);
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getQ1() { return q1; }
    public int getQ2() { return q2; }
    public int getQ3() { return q3; }
    public int getQ4() { return q4; }
    public int getQ5() { return q5; }
    public String getInterest() { return interest; }
    public String getRole() { return role; }
    public int getSkillLevel() { return skillLevel; }
    public int getTotalScore() { return totalScore; }
    public int getScaledScore() { return scaledScore; }
    public String getPersonalityType() { return personalityType; }

    // Setters
    public void setQ1(int q1) { this.q1 = q1; recalc(); }
    public void setQ2(int q2) { this.q2 = q2; recalc(); }
    public void setQ3(int q3) { this.q3 = q3; recalc(); }
    public void setQ4(int q4) { this.q4 = q4; recalc(); }
    public void setQ5(int q5) { this.q5 = q5; recalc(); }
    public void setTotalScore(int totalScore) {
        this.totalScore = totalScore;
        this.scaledScore = totalScore * 4;
    }
    public void setScaledScore(int scaledScore) {
        this.scaledScore = scaledScore;
        this.totalScore = Math.round(scaledScore / 4.0f);
    }
    public void setPersonalityType(String personalityType) {
        this.personalityType = personalityType;
    }

    private void recalc() {
        this.totalScore = q1 + q2 + q3 + q4 + q5;
        this.scaledScore = totalScore * 4;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s, %s, Skill: %d, Score: %d, %s)",
                id, name, interest, role, skillLevel, scaledScore,
                personalityType == null ? "Unclassified" : personalityType);
    }
}