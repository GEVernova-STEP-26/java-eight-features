import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static Map<String, Student> students = new HashMap<>();
    static Map<String, Instructor> instructors = new HashMap<>();
    static Map<String, Course> courses = new HashMap<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\nVIRTUAL CLASSROOM:");
            System.out.println("1. Add Student");
            System.out.println("2. Add Instructor");
            System.out.println("3. Create Course");
            System.out.println("4. Request Enrollment");
            System.out.println("5. Approve Enrollment");
            System.out.println("6. Add Assignment");
            System.out.println("7. Submit Assignment");
            System.out.println("8. Grade Assignment");
            System.out.println("9. View Grades");
            System.out.println("10. View All Students");
            System.out.println("11. View All Instructors");
            System.out.println("12. View All Courses");
            System.out.println("13. View Students in Course");
            System.out.println("14. View Instructor of Course");
            System.out.println("15. View Assignments of Course");
            System.out.println("0. Exit");
            System.out.println("Enter option:");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addInstructor();
                case 3 -> createCourse();
                case 4 -> requestEnrollment();
                case 5 -> approveEnrollment();
                case 6 -> addAssignment();
                case 7 -> submitAssignment();
                case 8 -> gradeAssignment();
                case 9 -> viewGrades();
                case 10 -> viewAllStudents();
                case 11 -> viewAllInstructors();
                case 12 -> viewAllCourses();
                case 13 -> viewStudentsInCourse();
                case 14 -> viewInstructorOfCourse();
                case 15 -> viewAssignmentsOfCourse();
                case 0 -> {
                    System.out.println("Exiting Virtual Classroom");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Student ID: ");
        String id = sc.nextLine();
        System.out.print("Student Name: ");
        String name = sc.nextLine();
        students.put(id, new Student(id, name));
        System.out.println("Student added successfully.");
    }

    static void addInstructor() {
        System.out.print("Instructor ID: ");
        String id = sc.nextLine();
        System.out.print("Instructor Name: ");
        String name = sc.nextLine();
        instructors.put(id, new Instructor(id, name));
        System.out.println("Instructor added successfully.");
    }

    static void createCourse() {
        System.out.print("Course ID: ");
        String cid = sc.nextLine();
        System.out.print("Course Name: ");
        String cname = sc.nextLine();
        System.out.print("Instructor ID: ");
        String iid = sc.nextLine();

        Instructor inst = instructors.get(iid);
        if (inst == null) {
            System.out.println("Instructor not found.");
            return;
        }

        courses.put(cid, new Course(cid, cname, inst));
        System.out.println("Course created successfully.");
    }

    static void requestEnrollment() {
        System.out.print("Student ID: ");
        Student s = students.get(sc.nextLine());
        System.out.print("Course ID: ");
        Course c = courses.get(sc.nextLine());

        if (s == null || c == null) {
            System.out.println("Invalid student or course.");
            return;
        }

        c.requestEnrollment(s);
        System.out.println("Enrollment request submitted.");
    }

    static void approveEnrollment() {
        System.out.print("Course ID: ");
        Course c = courses.get(sc.nextLine());
        if (c != null) c.approveEnrollments();
        else System.out.println("Invalid course.");
    }

    static void addAssignment() {
        System.out.print("Course ID: ");
        Course c = courses.get(sc.nextLine());
        if (c == null) {
            System.out.println("Invalid course.");
            return;
        }
        System.out.print("Assignment Title: ");
        String title = sc.nextLine();
        c.addAssignment(title);
        System.out.println("Assignment added.");
    }

    static void submitAssignment() {
        System.out.print("Student ID: ");
        Student s = students.get(sc.nextLine());
        System.out.print("Course ID: ");
        Course c = courses.get(sc.nextLine());
        System.out.print("Assignment Title: ");
        String title = sc.nextLine();

        if (s == null || c == null) {
            System.out.println("Invalid input.");
            return;
        }

        c.submitAssignment(s, title);
    }

    static void gradeAssignment() {
        System.out.print("Course ID: ");
        Course c = courses.get(sc.nextLine());
        if (c == null) {
            System.out.println("Invalid course.");
            return;
        }

        System.out.print("Student ID: ");
        String sid = sc.nextLine();
        System.out.print("Assignment Title: ");
        String title = sc.nextLine();
        System.out.print("Grade: ");
        int grade = sc.nextInt();
        sc.nextLine();

        c.gradeAssignment(sid, title, grade);
    }

    static void viewGrades() {
        System.out.print("Student ID: ");
        Student s = students.get(sc.nextLine());
        if (s != null) s.viewGrades();
        else System.out.println("Student not found.");
    }

    static void viewAllStudents() {
        students.values().forEach(System.out::println);
    }

    static void viewAllInstructors() {
        instructors.values().forEach(System.out::println);
    }

    static void viewAllCourses() {
        courses.values().forEach(System.out::println);
    }

    static void viewStudentsInCourse() {
        System.out.print("Course ID: ");
        Course c = courses.get(sc.nextLine());
        if (c != null) c.viewStudents();
    }

    static void viewInstructorOfCourse() {
        System.out.print("Course ID: ");
        Course c = courses.get(sc.nextLine());
        if (c != null) System.out.println(c.instructor);
    }

    static void viewAssignmentsOfCourse() {
        System.out.print("Course ID: ");
        Course c = courses.get(sc.nextLine());
        if (c != null) c.viewAssignments();
    }
}
