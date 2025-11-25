package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class FindSecondHighestNumberInList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(23, 12, 54, 12, 65, 2, 93, 60);
        Integer secondhighest = list.stream()
                .sorted((x, y) -> y - x)
                .skip(1)
                .findFirst()
                .get();
        System.out.println(secondhighest);
    }
}
