package stream_interview_questions.intermediate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupListOfWordsByLength {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "cat", "dog", "elephant", "frog");
        Map<Integer, List<String>> collect = words.stream()
                .collect(Collectors.groupingBy(
                        String::length
                ));
        System.out.println(collect);
    }
}
