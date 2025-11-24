package stream.easy.problems;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoinStrings {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple", "Banana", "Mango", "Orange");

        String result = fruits.stream().collect(Collectors.joining(",","[","]"));
        System.out.println(result);
    }
}
