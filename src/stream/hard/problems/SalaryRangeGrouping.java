package stream.hard.problems;

import stream.hard.data.Employee;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

public class SalaryRangeGrouping {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", 45000),
                new Employee("Bob", 78000),
                new Employee("Charlie", 120000),
                new Employee("David", 99000),
                new Employee("Eva", 30000),
                new Employee("Frank", 105000)
        );

        employees.stream()
                .collect(
                        Collectors.groupingBy(
                                SalaryRangeGrouping::getSalaryRange
                        ,LinkedHashMap::new
                        ,Collectors.toList())
                )
                .entrySet()
                .forEach(System.out::println);
    }

    private static String getSalaryRange(Employee e) {
        if (e.getSalary() <= 50000) return "Low";
        if (e.getSalary() <= 100000) return "Medium";
        return "High";
    }
}
