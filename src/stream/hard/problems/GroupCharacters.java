package stream.hard.problems;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

public class GroupCharacters {

    public static String findTheType(Character c){
        if(Character.isLowerCase(c)) return "LOWERCASE";
        if(Character.isUpperCase(c)) return "UPPERCASE";
        if(Character.isDigit(c)) return "DIGIT";
        return "OTHER";
    }
    public static void main(String[] args) {
        List<Character> chars = Arrays.asList(
                'A', 'b', '3', 'Z', 'x', '#', '7', 'm', '@'
        );

        chars.stream().collect(
                Collectors.groupingBy(
                        GroupCharacters::findTheType,
                        LinkedHashMap::new,
                        Collectors.toSet()
                )
        ).entrySet().forEach(System.out::println);
































        /*chars.stream()
                .collect(
                        Collectors.groupingBy(
                                GroupCharacters::findType,
                                LinkedHashMap::new,
                                Collectors.toList()
                        )
                ).entrySet()
                .forEach(System.out::println);
    }

    private static String findType(Character c) {
        if(Character.isUpperCase(c)) return "UPPERCASE";
        if(Character.isLowerCase(c)) return "LOWERCASE";
        if(Character.isDigit(c)) return "DIGIT";
        return "OTHER"; */
    }
}
