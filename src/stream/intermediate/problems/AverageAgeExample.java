package stream.intermediate.problems;

import stream.intermediate.data.Person;

import java.util.Arrays;
import java.util.List;

public class AverageAgeExample {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
                new Person("Alice", 25),
                new Person("Bob", 30),
                new Person("Charlie", 28),
                new Person("David", 35)
        );

        people.stream().map(Person::getAge).mapToInt(Integer::intValue).average().ifPresent(System.out::println);
    }
}
