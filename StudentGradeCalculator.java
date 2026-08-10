import java.util.Scanner;

public class StudentGradeCalculator {

    public static double calculateAverage(double midterm, double finalExam) {
        return midterm * 0.40 + finalExam * 0.60;
    }

    public static char calculateLetterGrade(double average) {

        if (average >= 90) {
            return 'A';
        } else if (average >= 80) {
            return 'B';
        } else if (average >= 70) {
            return 'C';
        } else if (average >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter midterm grade: ");
        double midterm = input.nextDouble();

        System.out.print("Enter final grade: ");
        double finalExam = input.nextDouble();

        double average = calculateAverage(midterm, finalExam);

        char letterGrade = calculateLetterGrade(average);

        System.out.println("\n--- Student Result ---");
        System.out.println("Student: " + name);
        System.out.println("Average: " + average);
        System.out.println("Letter Grade: " + letterGrade);

        if (average >= 60) {
            System.out.println("Status: Passed");
        } else {
            System.out.println("Status: Failed");
        }

        input.close();
    }
}