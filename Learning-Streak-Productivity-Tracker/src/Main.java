public class Main {
    public static void main(String[] args) {
        boolean learn = true;
        boolean practice = true;
        boolean homework = true;
        int problems = 6;
        double hours = 2.2;

        int fullyCompletedDays = 0;
        int partiallyCompletedDays = 0;
        int missedDays = 0;
        int productiveDays = 0;
        int totalProblems = 0;
        double totalHours = 0.0;
        int currentStreak = 0;
        int maxStreak = 0;

        double averageStudyHours = totalHours / 7.0;
        double completionPercentage = ((double) fullyCompletedDays / 7.0) * 100.0;
    }
}
