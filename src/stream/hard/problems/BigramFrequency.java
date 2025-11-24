package stream.hard.problems;

import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BigramFrequency {
    public static void main(String[] args) {
        String paragraph = "Java is great and Java is fun. Java is powerful!";
    }
}














/*String paragraph = "Java is great and Java is fun. Java is powerful!";
        String[] str = paragraph.toLowerCase().replaceAll("[^a-z\\s]","").split(" ");

        IntStream.range(0,str.length-1).mapToObj(i->str[i]+" "+str[i+1])
                .collect(
                        Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())
                ).entrySet()
                .forEach(System.out::println);*/