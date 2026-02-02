package Employee_Data_Processing;

import java.util.*;
import java.util.stream.*;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Hrudaya", "Engineering", 90000),
                new Employee(2, "Sreeram", "Engineering", 85000),
                new Employee(3, "Risha", "HR", 85000),
                new Employee(4, "Yatin", "Sales", 120000)
        );

        Map<String, Double> avgSalaryByDept =
                employees.stream()
                        .filter(e -> e.getDepartment().equals("Engineering"))
                        .filter(e -> e.getSalary() > 80000)
                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary)
                        ));

        System.out.println(avgSalaryByDept);
    }
}
