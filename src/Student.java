
import java.util.HashMap;
import java.util.Map;

public class Student {

    private int studentId;
    private String name;
    private Map<String, Double> courses;

    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.courses = new HashMap<>();
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public void addCourseScore(String course, double score) {
        if (course == null || course.trim().isEmpty()) {
            throw new IllegalArgumentException("Course cannot be empty");
        }

        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(
                "Score must be between 0 and 100"
            );
        }

        courses.put(course, score);
    }

    public Map<String, Double> getCourses() {
        return new HashMap<>(courses);
    }

    public double calculateAverage() {
        if (courses.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (double score : courses.values()) {
            total += score;
        }

        return total / courses.size();
    }

    public double calculateGPA() {
        return calculateAverage() / 10.0;
    }

    public String getGrade() {
        double average = calculateAverage();

        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";

        return "F";
    }
}
