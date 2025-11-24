package stream.hard.problems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class LongestWordFinder {
    public static void main(String[] args) {
        String sentence = "The quick, brown fox jumped over the lazy dog!";

        String[] str = sentence.replaceAll("[^a-z\\s]","").split(" ");

        Arrays.stream(str)
                .max(Comparator.comparing(String::length))
                .ifPresent(System.out::println);




























        /*String[] s = sentence.
                toLowerCase().
                replaceAll("[^a-z\\s]", "")
                .split(" ");
        Arrays.stream(s)
                .max(Comparator.comparing(String::length))
                .ifPresent(System.out::println);

        Arrays.stream(s)
                .collect(
                        Collectors.groupingBy(
                                String::length,
                                LinkedHashMap::new,
                                Collectors.toList()
                        )
                ).entrySet()
                .forEach(System.out::println);*/

    }
}
