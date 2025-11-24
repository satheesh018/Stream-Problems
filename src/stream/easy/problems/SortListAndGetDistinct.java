package stream.easy.problems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortListAndGetDistinct {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5,5,1,5, 1, 8, 3, 2, 10);
        numbers.stream().distinct()
                .sorted(Comparator.reverseOrder()).toList().forEach(System.out::println);
    }
}
