package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoinAllStringInList {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple", "Avacado", "Pineapple", "Banana", "Cherry", "Grapes", "Papaya");
        String collect = fruits.stream()
                .collect(Collectors.joining(", ", "[ ", " ]"));
        System.out.println(collect);
    }
}
