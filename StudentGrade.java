import java.util.Scanner;

public class StudentGrade {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT GRADE MANAGEMENT SYSTEM =====");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks in Subject 1: ");
        int mark1 = sc.nextInt();

        System.out.print("Enter Marks in Subject 2: ");
        int mark2 = sc.nextInt();

        System.out.print("Enter Marks in Subject 3: ");
        int mark3 = sc.nextInt();

        double average = (mark1 + mark2 + mark3) / 3.0;

        char grade;

        if (average >= 90)
            grade = 'A';
        else if (average >= 75)
            grade = 'B';
        else if (average >= 50)
            grade = 'C';
        else
            grade = 'F';

        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.println("Student Name : " + name);
        System.out.println("Subject 1    : " + mark1);
        System.out.println("Subject 2    : " + mark2);
        System.out.println("Subject 3    : " + mark3);
        System.out.println("Average      : " + average);
        System.out.println("Grade        : " + grade);

        sc.close();
    }
}