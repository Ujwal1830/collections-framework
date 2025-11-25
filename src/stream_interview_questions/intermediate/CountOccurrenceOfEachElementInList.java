package stream_interview_questions.intermediate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOccurrenceOfEachElementInList {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList(
                "Apple", "Banana", "Orange", "Apple", "Mango", "Banana", "Apple"
        );
        Map<String, Long> collect = fruits.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));
        System.out.println(collect);
    }
}
