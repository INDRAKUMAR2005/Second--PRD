public class Main {
    public static void main(String[] args) {
        int fullyCompletedDays = 0;
        int partiallyCompletedDays = 0;
        int missedDays = 0;
        int productiveDays = 0;
        int totalProblems = 0;
        double totalHours = 0.0;
        int currentStreak = 0;
        int maxStreak = 0;

        int day = 1;
        while (day <= 7) {
            boolean learn = false;
            boolean practice = false;
            boolean homework = false;
            int problems = 0;
            double hours = 0.0;

            switch (day) {
                case 1:
                    break;
            }

            if (problems < 0 || hours < 0.0) {
                System.out.println("ERROR: Invalid input values. Problems solved and study hours cannot be negative.");
                return;
            }

            if (learn && practice && homework) {
                fullyCompletedDays++;
                currentStreak++;
                if (currentStreak > maxStreak) {
                    maxStreak = currentStreak;
                }
            } else {
                currentStreak = 0;
                if (learn || practice || homework) {
                    partiallyCompletedDays++;
                } else {
                    missedDays++;
                }
            }

            if (problems >= 5 && hours >= 2.0) {
                productiveDays++;
            }

            totalProblems += problems;
            totalHours += hours;
            day++;
        }

        double averageStudyHours = totalHours / 7.0;
        double completionPercentage = ((double) fullyCompletedDays / 7.0) * 100.0;

        String consistencyCategory;
        String motivationMessage;

        if (completionPercentage >= 85.0) {
            consistencyCategory = "Excellent";
            motivationMessage = "Outstanding consistency! Keep up the brilliant work.";
        } else if (completionPercentage >= 70.0) {
            consistencyCategory = "Very Good";
            motivationMessage = "Great job! You are maintaining a highly productive routine.";
        } else if (completionPercentage >= 50.0) {
            consistencyCategory = "Good";
            motivationMessage = "Reduce missed days and continue building consistency.";
        } else if (completionPercentage >= 30.0) {
            consistencyCategory = "Fair";
            motivationMessage = "Try to set a fixed schedule to improve your daily learning completion.";
        } else {
            consistencyCategory = "Poor";
            motivationMessage = "Start small. Completing just one activity a day builds the foundation.";
        }
    }
}
