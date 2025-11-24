package stream.intermediate.problems;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GroupByLength {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "bat", "ball", "cat", "banana", "dog","goat");

        words.stream()
                .collect(
                        Collectors.groupingBy(String::length)
                ).entrySet()
                .forEach(System.out::println);

    }
}
