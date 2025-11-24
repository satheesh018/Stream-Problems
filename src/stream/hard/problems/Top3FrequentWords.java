package stream.hard.problems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Top3FrequentWords {
    public static void main(String[] args) {
        String paragraph = "Java is great great is. Java is object oriented. Java streams are powerful, and Java is fun!";

        String[] str = paragraph.toLowerCase().replaceAll("[^a-z\\s]","").split(" ");
        Arrays.stream(str)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ).entrySet()
                .stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .forEach(System.out::println);
    }
}
