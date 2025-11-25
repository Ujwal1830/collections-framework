package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class CountGreaterThan5 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(17,2,13,4,11,6,7,8,9,10);
        Long count = list.stream()
                .filter(x -> x > 5)
                .count();
        System.out.println(count);
    }
}
