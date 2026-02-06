public class GradeReport {

   
    public static void executeGradeReport(double score) {

       // Validate score
        if (!validateScore(score)) {
            System.out.println("Invalid Score");
            return;   
        }

        // Calculate letter grade
        char grade = calculateLetterGrade(score);

        //  Display performance message
        displayPerformanceMessage(grade);
    }


     // These methods serves as helper methods

    public static boolean validateScore(double score) {
        return score >= 0 && score <= 100;
    }

    public static char calculateLetterGrade(double score) {
        if (score >= 90) return 'A';
        else if (score >= 80) return 'B';
        else if (score >= 70) return 'C';
        else if (score >= 60) return 'D';
        else return 'F';
    }

    public static void displayPerformanceMessage(char grade) {
        switch (grade) {
            case 'A':
                System.out.println("Excellent work!");
                break;
            case 'B':
                System.out.println("Good job!");
                break;
            case 'C':
                System.out.println("Satisfactory performance.");
                break;
            case 'D':
                System.out.println("Needs improvement.");
                break;
            case 'F':
                System.out.println("Failing — seek help.");
                break;
            default:
                System.out.println("Unknown grade.");
        }
    }

  
}
