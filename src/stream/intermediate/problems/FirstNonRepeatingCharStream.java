package stream.intermediate.problems;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharStream {
    public static void main(String[] args) {
        String str = "swiss";
        Arrays.stream(str.split(""))
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()
                        )
                ).entrySet().stream().filter(e->e.getValue()==1).map(Map.Entry::getKey).findFirst().ifPresent(System.out::println);
    }
}
