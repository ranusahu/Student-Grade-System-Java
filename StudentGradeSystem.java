import java.util.Scanner;

class Student {
    String name;
    int[] marks = new int[3];

    // Method to calculate average
    double calculateAverage() {
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }
        return sum / 3.0;
    }

    // Method to calculate grade
    char calculateGrade(double avg) {
        if (avg >= 75)
            return 'A';
        else if (avg >= 60)
            return 'B';
        else if (avg >= 40)
            return 'C';
        else
            return 'F';
    }
}

public class StudentGradeSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        // Input name
        System.out.print("Enter student name: ");
        s.name = sc.nextLine();

        // Input marks
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter marks of subject " + (i + 1) + ": ");
            s.marks[i] = sc.nextInt();
        }

        double avg = s.calculateAverage();
        char grade = s.calculateGrade(avg);

        // Display report
        System.out.println("\n----- Student Report -----");
        System.out.println("Name: " + s.name);
        System.out.println("Average Marks: " + avg);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}

    

