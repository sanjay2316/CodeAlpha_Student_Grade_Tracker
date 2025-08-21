import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    ArrayList<Integer> grades;

    Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    double getAverage() {
        if (grades.isEmpty()) return 0;
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.size();
    }

    int getHighest() {
        if (grades.isEmpty()) return 0;
        int max = grades.get(0);
        for (int grade : grades) {
            if (grade > max) max = grade;
        }
        return max;
    }

    int getLowest() {
        if (grades.isEmpty()) return 0;
        int min = grades.get(0);
        for (int grade : grades) {
            if (grade < min) min = grade;
        }
        return min;
    }
}

public class StudentGradeTracker {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== Student Grade Tracker ===");

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Add Grades");
            System.out.println("3. Show Report");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> addStudent();
                case 2 -> addGrades();
                case 3 -> showReport();
                case 4 -> {
                    System.out.println("Exiting... Thank you!");
                    return;
                }
                default -> System.out.println("Invalid option! Try again.");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        students.add(new Student(name));
        System.out.println("Student added successfully.");
    }

    static void addGrades() {
        if (students.isEmpty()) {
            System.out.println("No students found. Add a student first.");
            return;
        }

        showStudents();
        System.out.print("Choose student number: ");
        int index = scanner.nextInt() - 1;

        if (index < 0 || index >= students.size()) {
            System.out.println("Invalid student selection.");
            return;
        }

        System.out.print("Enter number of grades: ");
        int count = scanner.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            int grade = scanner.nextInt();
            students.get(index).grades.add(grade);
        }

        System.out.println("Grades added successfully.");
    }

    static void showReport() {
        if (students.isEmpty()) {
            System.out.println("No students to show.");
            return;
        }

        System.out.println("\n=== Student Report ===");
        for (Student student : students) {
            System.out.println("Name: " + student.name);
            System.out.println("Grades: " + student.grades);
            System.out.printf("Average: %.2f\n", student.getAverage());
            System.out.println("Highest: " + student.getHighest());
            System.out.println("Lowest: " + student.getLowest());
            System.out.println("---------------------------");
        }
    }

    static void showStudents() {
        System.out.println("\n--- Students ---");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).name);
        }
    }
}
