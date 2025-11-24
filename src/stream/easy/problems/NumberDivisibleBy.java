package stream.easy.problems;

import java.util.Arrays;
import java.util.List;

public class NumberDivisibleBy {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 7, 10, 14);

        numbers.stream().filter(n->n%3==0).toList().forEach(
                System.out::println
        );

    }
}
