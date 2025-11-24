package stream.intermediate.problems;

import stream.intermediate.data.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortEmployeesBySalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1,"John", "HR", 50000),
                new Employee(6,"Satheesh", "HR", 50000),
                new Employee(2,"Jane", "IT", 70000),
                new Employee(3,"Mike", "IT", 80000),
                new Employee(4,"Sara", "Finance", 60000),
                new Employee(5,"Paul", "HR", 55000)
        );

        employees.stream()
                .sorted(
                        Comparator.comparing(
                                Employee::getSalary
                        ).reversed()
                ).forEach(System.out::println);


        employees.stream().collect(
                Collectors.groupingBy(e->e.getSalary()+" "+e.getDepartment())
        ).entrySet().forEach(System.out::println);
    }
}
