package stream.easy.problems;

import java.util.Arrays;
import java.util.List;

public class FindDistinct {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 2, 8, 2, 3, 5, 9, 3);

        numbers.stream().distinct().forEach(
                System.out::println
        );

    }
}
