public class PersonalityClassifier {

    public int calculateTotal(int q1, int q2, int q3, int q4, int q5) {
        return q1 + q2 + q3 + q4 + q5;
    }

    public int calculateScaledScore(int total) {
        return total * 4;
    }

    public String getPersonalityType(int scaledScore) {
        if (scaledScore >= 90 && scaledScore <= 100) return "Leader";
        if (scaledScore >= 70 && scaledScore < 90) return "Balanced";
        if (scaledScore >= 50 && scaledScore < 70) return "Thinker";
        return "Undefined";
    }
}