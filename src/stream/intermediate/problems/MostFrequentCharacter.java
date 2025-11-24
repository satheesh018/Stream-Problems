package stream.intermediate.problems;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentCharacter {
    public static void main(String[] args) {
        String input = "bananabbb";
        Arrays.stream(input.split(""))
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ).entrySet()
                .stream().max(Map.Entry.comparingByValue())
//                .map(Map.Entry::getKey)
                .ifPresent(System.out::println);
    }
}
