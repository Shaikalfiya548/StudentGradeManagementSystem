
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GradeManager manager = new GradeManager();

        while (true) {

            System.out.println("\n===== STUDENT GRADE MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. Add Course Score");
            System.out.println("3. View All Students");
            System.out.println("4. View Student Grade Sheet");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:
                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        manager.addStudent(new Student(id, name));
                        break;

                    case 2:
                        System.out.print("Enter Student ID: ");
                        int sid = sc.nextInt();
                        sc.nextLine();

                        Student student = manager.findStudent(sid);

                        if (student == null) {
                            System.out.println("Student not found!");
                            break;
                        }

                        System.out.print("Enter Course Name: ");
                        String course = sc.nextLine();

                        System.out.print("Enter Score: ");
                        double score = sc.nextDouble();

                        student.addCourseScore(course, score);

                        System.out.println("Score added successfully!");
                        break;

                    case 3:
                        manager.displayAllStudents();
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        int searchId = sc.nextInt();

                        manager.displayGradeSheet(searchId);
                        break;

                    case 5:
                        System.out.println("Thank you! Goodbye.");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
