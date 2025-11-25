package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class FindAllDistinct {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,3,4,5,6,7,10);
        List<Integer> distinct = list.stream()
                .distinct().toList();
        System.out.println(distinct);

    }
}
