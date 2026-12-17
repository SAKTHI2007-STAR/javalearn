public class GradeProcessor {

    static double calculateAverage(int m1, int m2, int m3,
                                   double w1, double w2, double w3) {
        return m1 * w1 + m2 * w2 + m3 * w3;
    }

    static String getGrade(double average) {
        return average >= 90 ? "A" :
               average >= 75 ? "B" :
               average >= 60 ? "C" : "F";
    }

    static boolean isPassed(double average, int m1, int m2, int m3) {
        return average >= 40 &&
                ((m1 >= 35 && m2 >= 35) ||
                 (m1 >= 35 && m3 >= 35) ||
                 (m2 >= 35 && m3 >= 35));
    }

    static void processStudent(String name, int a, int b, int c) {

        double average = calculateAverage(a, b, c, 0.3, 0.3, 0.4);

        System.out.println("\nStudent: " + name);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + getGrade(average));
        System.out.println("Pass: " + isPassed(average, a, b, c));
    }

    public static void main(String[] args) {

        processStudent("Arun", 95, 90, 92);
        processStudent("Bala", 80, 75, 70);
        processStudent("Charan", 60, 55, 65);
        processStudent("David", 10, 80, 90);
    }
}