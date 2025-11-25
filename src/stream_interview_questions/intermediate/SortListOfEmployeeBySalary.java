package stream_interview_questions.intermediate;

import stream_interview_questions.utilClasses.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortListOfEmployeeBySalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("1", "Ujwal", 27, "Development", 50000),
                new Employee("2", "Kartik", 35, "Testing", 120000),
                new Employee("3", "Kiran", 23, "Pharmaceutical", 40000),
                new Employee("4", "Palash", 29, "Development", 90000),
                new Employee("5", "Piyush", 27, "Testing", 60000)
        );
        List<Employee> listAsc = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .toList();
        List<Employee> listDesc = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .toList();
        System.out.println(listAsc);
        System.out.println(listDesc);
    }
}
