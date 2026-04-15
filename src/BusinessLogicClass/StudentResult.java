package BusinessLogicClass;

import java.util.Scanner;

public class StudentResult {
	String studentName;
    int studentId;
    String courseName;
    double totalMarks;

    // Parameterized Constructor
    StudentResult(String studentName, int studentId, String courseName, double initialMarks) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.courseName = courseName;

        if (initialMarks > 0) {
            this.totalMarks = initialMarks;
        } else {
            this.totalMarks = 0;
            System.out.println("Invalid marks entered");
        }

        System.out.println("Student Record Created Successfully");
    }

    // Method to add marks
    void addMarks(double marks) {
        if (marks <= 0) {
            System.out.println("Invalid marks entered");
        } else {
            totalMarks += marks;
            System.out.println("Marks added successfully. Updated Total Marks: " + totalMarks);
        }
    }

    // Method to calculate grade
    void calculateGrade() {
        if (totalMarks <= 0) {
            System.out.println("No marks available to calculate grade");
            return;
        }

        String grade;

        if (totalMarks >= 90) {
            grade = "A";
        } else if (totalMarks >= 80) {
            grade = "B";
        } else if (totalMarks >= 70) {
            grade = "C";
        } else if (totalMarks >= 60) {
            grade = "D";
        } else {
            grade = "Fail";
        }

        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Grade: " + grade);
    }

    // Method to view total marks
    void viewTotalMarks() {
        System.out.println("Total Marks: " + totalMarks);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: User Input
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Course Name: ");
        String course = sc.nextLine();

        System.out.print("Enter First Subject Marks: ");
        double marks = sc.nextDouble();

        // Create Object
        StudentResult student = new StudentResult(name, id, course, marks);

        int choice;

        // Menu Loop
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add more subject marks");
            System.out.println("2. Calculate grade");
            System.out.println("3. View total marks");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter marks to add: ");
                    double newMarks = sc.nextDouble();
                    student.addMarks(newMarks);
                    break;

                case 2:
                    student.calculateGrade();
                    break;

                case 3:
                    student.viewTotalMarks();
                    break;

                case 4:
                    System.out.println("Thank You! Result Processing Completed.");
                    break;

                default:
                    System.out.println("Invalid option");
            }

        } while (choice != 4);

        sc.close();
    }
}


