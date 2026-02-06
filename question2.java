public class ClassAverage {

    // Version 1: takes two scores
    public static double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2.0;
    }

    // Version 2: takes three scores
    public static double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3.0;
    }

    // Version 3: takes an array of scores
    public static double calculateClassAverage(double[] scores) {
        if (scores == null || scores.length == 0) {
            return 0.0; 
        }

        double sum = 0;
        for (double s : scores) {
            sum += s;
        }
        return sum / scores.length;
    }

 
}
