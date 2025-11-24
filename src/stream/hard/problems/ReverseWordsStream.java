package stream.hard.problems;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseWordsStream {
    public static void main(String[] args) {
        String sentence = "Java streams are powerful";
        //avaJ smaerts era lufrewop

        String str = Arrays.stream(sentence.split(" "))
                .map(
                        s -> Arrays.stream(s.split(""))
                                .reduce("", (a, b) -> b + a)
                )
                .collect(Collectors.joining(" "));

        System.out.println(str);
















        /*String str = Arrays.stream(sentence.split(" "))
                .map(
                        s -> Arrays.stream(s.split(""))
                                .reduce("", (a, b) -> b + a)
                )
                .collect(Collectors.joining(" "));*/

        System.out.println(str);
    }
}
