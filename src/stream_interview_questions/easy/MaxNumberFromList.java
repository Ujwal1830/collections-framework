package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class MaxNumberFromList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Integer maxNumberFromList = list.stream()
                .reduce((x, y) -> Integer.max(x, y))
                .get();
        System.out.println(maxNumberFromList);
    }
}
