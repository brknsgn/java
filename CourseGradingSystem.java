import java.util.Scanner;

// Abstract base class for all types of students
abstract class Student {
    protected String name;
    protected double[][] grades = new double[3][2]; // 2D array: 3 courses, 2 grades (midterm, final)

    public Student(String name) {
        this.name = name;
    }
 // Calculates weighted average: midterm 40%, final 60% per course
    public double calculateAverage() {
        double total = 0;
        for (int i = 0; i < 3; i++) {
            total += grades[i][0] * 0.4 + grades[i][1] * 0.6;
        }
        return total / 3;
    }
 // Abstract method to be implemented by subclasses
    public abstract String getGradeCategory();
 // Displays student information
    public void displayInfo() {
        double avg = calculateAverage();
        System.out.println("Name: " + name);
        System.out.printf("Average: %.1f\n", avg);
        System.out.println("Grade Category: " + getGradeCategory());
    }
}

// Undergraduate student subclass
class UndergraduateStudent extends Student {
    public UndergraduateStudent(String name) {
        super(name);
    }
    // Determines grade category based on average
    @Override
    public String getGradeCategory() {
        double avg = calculateAverage();
        if (avg >= 85) return "Excellent";
        else if (avg >= 70) return "Good";
        else if (avg >= 50) return "Average";
        else return "Fail";
    }
}

// Graduate student subclass
class GraduateStudent extends Student {
    public GraduateStudent(String name) {
        super(name);
    }

    @Override
    public String getGradeCategory() {
        double avg = calculateAverage();
        if (avg >= 85) return "Excellent";
        else if (avg >= 70) return "Good";
        else if (avg >= 50) return "Average";
        else return "Fail";
    }
}

// International student subclass
class InternationalStudent extends Student {
    public InternationalStudent(String name) {
        super(name);
    }

    @Override
    public String getGradeCategory() {
        double avg = calculateAverage();
        if (avg >= 85) return "Excellent";
        else if (avg >= 70) return "Good";
        else if (avg >= 50) return "Average";
        else return "Fail";
    }
}

// Main class to run the grading system
public class CourseGradingSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = input.nextInt();
        input.nextLine(); 

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = input.nextLine();

            System.out.print("Is the student (1) Undergraduate, (2) Graduate, (3) International? ");
            int type = input.nextInt();
            input.nextLine(); 

            Student student = null;
            switch (type) {
                case 1:
                    student = new UndergraduateStudent(name);
                    break;
                case 2:
                    student = new GraduateStudent(name);
                    break;
                case 3:
                    student = new InternationalStudent(name);
                    break;
                default:
                    System.out.println("Invalid type, defaulting to Undergraduate.");
                    student = new UndergraduateStudent(name);
            }

            System.out.println("Enter grades for 3 courses (Midterm and Final):");
            for (int j = 0; j < 3; j++) {
                System.out.print("Course " + (j + 1) + ": ");
                student.grades[j][0] = input.nextDouble(); // midterm
                student.grades[j][1] = input.nextDouble(); // final
            }
            input.nextLine(); 

            students[i] = student;
        }
     // Print report for all student
        System.out.println("\n--- Student Grades Report ---");
        for (Student s : students) {
            s.displayInfo();
            System.out.println();
        }}}

        



 


