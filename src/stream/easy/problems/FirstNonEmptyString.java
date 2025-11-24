package stream.easy.problems;

import java.util.Arrays;
import java.util.List;

public class FirstNonEmptyString {
    public static void main(String[] args) {
        List<String> strings = Arrays.asList("", "", "Hello", "World", "");
        strings.stream()
                .filter(s->!s.isEmpty())
                .findFirst()
                .ifPresent(System.out::println);
    }
}
