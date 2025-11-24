package stream.easy.problems;

import java.util.Arrays;
import java.util.List;

public class CountStartingWithA {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple", "Banana", "Avocado", "Mango", "Apricot");

        Long value=fruits.stream().filter(fr->fr.startsWith("A")).count();
        System.out.println(value);

    }
}
