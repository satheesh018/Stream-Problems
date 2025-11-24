package stream.hard.problems;

import stream.hard.data.WorkRecord;
import stream.intermediate.data.Employee;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeesWith3Departments {
    public static void main(String[] args) {
        List<WorkRecord> records = List.of(
                new WorkRecord("John", "IT"),
                new WorkRecord("John", "Finance"),
                new WorkRecord("Alice", "Finance"),
                new WorkRecord("Alice", "HR"),
                new WorkRecord("Alice", "HR"),
                new WorkRecord("Bob", "Finance"),
                new WorkRecord("David", "IT"),
                new WorkRecord("David", "Finance"),
                new WorkRecord("David", "HR"),
                new WorkRecord("David", "Admin")
        );
        records.stream()
                .collect(
                        Collectors.groupingBy(
                                WorkRecord::getEmployeeName,
                                Collectors.mapping(
                                        WorkRecord::getDepartment,
                                        Collectors.toSet()
                                )
                        )
                ).entrySet()
                .stream()
                .filter(entry->entry.getValue().size()>=3)
                .forEach(System.out::println);
    }
}
