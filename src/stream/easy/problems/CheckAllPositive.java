package stream.easy.problems;

import java.util.Arrays;
import java.util.List;

public class CheckAllPositive {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 10, 3, 8, 2,-10);

        Boolean result = numbers.stream().allMatch(n->n>=0);

        System.out.println(result);
    }
}
