import java.util.*;

public class Course {

    String id;
    String name;
    Instructor instructor;

    List<Student> enrolledStudents = new ArrayList<>();
    Queue<Student> enrollmentRequests = new LinkedList<>();

    List<String> assignments = new ArrayList<>();
    Map<String, Map<String, Integer>> assignmentGrades = new HashMap<>();

    Course(String id, String name, Instructor instructor) {
        this.id = id;
        this.name = name;
        this.instructor = instructor;
    }

    void requestEnrollment(Student s) {
        if (enrolledStudents.contains(s)) {
            System.out.println("Student already enrolled.");
            return;
        }
        enrollmentRequests.add(s);
    }

    void approveEnrollments() {
        if (enrollmentRequests.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }
        while (!enrollmentRequests.isEmpty()) {
            Student s = enrollmentRequests.poll();
            enrolledStudents.add(s);
            System.out.println("Enrollment approved for " + s.name);
        }
    }

    void addAssignment(String title) {
        assignments.add(title);
        assignmentGrades.put(title, new HashMap<>());
    }

    void submitAssignment(Student s, String assignment) {
        if (!enrolledStudents.contains(s)) {
            System.out.println("Student not enrolled.");
            return;
        }
        if (!assignments.contains(assignment)) {
            System.out.println("Assignment not found.");
            return;
        }
        System.out.println("Assignment submitted successfully.");
    }

    void gradeAssignment(String studentId, String assignment, int grade) {
        if (!assignmentGrades.containsKey(assignment)) {
            System.out.println("Invalid assignment.");
            return;
        }
        assignmentGrades.get(assignment).put(studentId, grade);
        System.out.println("Grade assigned.");
    }

    void viewStudents() {
        if (enrolledStudents.isEmpty()) {
            System.out.println("No students enrolled.");
            return;
        }
        enrolledStudents.forEach(System.out::println);
    }

    void viewAssignments() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments available.");
            return;
        }
        assignments.forEach(System.out::println);
    }

    @Override
    public String toString() {
        return "Course{id='" + id + "', name='" + name +
                "', instructor='" + instructor.name + "'}";
    }
}
