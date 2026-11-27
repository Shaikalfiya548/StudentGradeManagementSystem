
import java.util.ArrayList;

public class GradeManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Register a new student
    public void addStudent(Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        System.out.println("Student registered successfully!");
    }

    // Search student using ID
    public Student findStudent(int id) {

        for (Student student : students) {
            if (student.getStudentId() == id) {
                return student;
            }
        }

        return null;
    }

    // Display all students
    public void displayAllStudents() {

        System.out.println("\nID\tName\tAverage\tGPA\tGrade");

        for (Student student : students) {

            System.out.printf(
                "%d\t%s\t%.2f\t%.2f\t%s%n",
                student.getStudentId(),
                student.getName(),
                student.calculateAverage(),
                student.calculateGPA(),
                student.getGrade()
            );
        }
    }

    // Display individual grade sheet
    public void displayGradeSheet(int id) {

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\n===== STUDENT GRADE SHEET =====");

        System.out.println("Student ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getName());

        System.out.println("\nCourse\t\tScore");

        student.getCourses().forEach((course, score) ->
            System.out.printf("%-15s %.2f%n", course, score)
        );

        System.out.println("Average: " + student.calculateAverage());
        System.out.println("GPA: " + student.calculateGPA());
        System.out.println("Grade: " + student.getGrade());
    }
}
