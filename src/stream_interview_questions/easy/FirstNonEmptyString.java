package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class FirstNonEmptyString {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("", "", "banana", "apple", "");
        String firstNonEmptyStrings = list.stream()
                .filter(x -> !x.isEmpty())
                .findFirst()
                .get();
        System.out.println(firstNonEmptyStrings);
    }
}
