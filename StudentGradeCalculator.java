import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int subjectCount;
        int totalMarks = 0;

        System.out.print("Enter total number of subjects: ");
        subjectCount = input.nextInt();

        for (int i = 1; i <= subjectCount; i++) {

            System.out.print("Enter marks for subject " + i + ": ");
            int marks = input.nextInt();

            if (marks < 0 || marks > 100) {

                System.out.println("Please enter valid marks between 0 and 100");
                i--;
                continue;
            }

            totalMarks = totalMarks + marks;
        }

        double average = (double) totalMarks / subjectCount;

        String grade;

        if (average >= 90) {

            grade = "A";

        } else if (average >= 80) {

            grade = "B";

        } else if (average >= 70) {

            grade = "C";

        } else if (average >= 60) {

            grade = "D";

        } else {

            grade = "F";
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Total Marks = " + totalMarks);
        System.out.println("Average Percentage = " + average + "%");
        System.out.println("Grade = " + grade);

        input.close();
    }
}