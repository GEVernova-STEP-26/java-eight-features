import java.util.HashMap;
import java.util.Map;

public class Student {

    String id;
    String name;
    Map<String, Integer> grades = new HashMap<>();

    Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    void addGrade(String assignment, int grade) {
        grades.put(assignment, grade);
    }

    void viewGrades() {
        if (grades.isEmpty()) {
            System.out.println("No grades available.");
            return;
        }
        grades.forEach((a, g) -> System.out.println(a + " : " + g));
    }

    @Override
    public String toString() {
        return "Student{id='" + id + "', name='" + name + "'}";
    }
}
