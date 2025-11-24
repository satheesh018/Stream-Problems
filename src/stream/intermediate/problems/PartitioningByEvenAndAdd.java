package stream.intermediate.problems;

import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

public class PartitioningByEvenAndAdd {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        numbers.stream()
                .collect(
                        Collectors.partitioningBy(n -> n % 2 == 0)
                ).forEach((key, value) -> System.out.println((key ? "EVEN :" : "ADD") + value));
    }
}
