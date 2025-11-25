package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class FindFirstNumberGreaterThan10 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(122,21,3,4,5,61,7,18,9,10);
        Integer firstNumberGreaterThan10 = list.stream()
                .filter(x -> x > 10)
                .sorted()
                .findFirst()
                .get();
        System.out.println(firstNumberGreaterThan10);
    }
}
