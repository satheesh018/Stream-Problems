package stream.hard.problems;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class SlidingWindowAverage {
    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(4, 8, 15, 16, 23, 42);
        int window = 3;
        // Output: [9.0, 13.0, 18.0, 27.0]
        IntStream.range(0,input.size()-(window-1))
                .mapToObj(i->input.subList(i,i+window))
                .map(
                        s->s.stream().mapToInt(Integer::intValue).sum()/window
                )
                .toList().forEach(System.out::println);


















        /*
        IntStream.range(0,input.size()-(window-1))
                .mapToObj(i->input.subList(i,i+window))
                .map(
                        sub->sub.stream()
                                .mapToInt(Integer::intValue)
                                .sum()/window
                ).forEach(System.out::println);*/
    }
}
