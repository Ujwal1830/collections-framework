package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class FlattenList {
    public static void main(String[] args) {
        List<List<Integer>> listOfList = Arrays.asList(
                Arrays.asList(1,2,3,4,5),
                Arrays.asList(6,7,8,9,3),
                Arrays.asList(4,5,6,7,10)
        );
        List<Integer> flatList = listOfList.stream().flatMap(x -> x.stream().distinct()).distinct().toList();
        System.out.println(flatList);
    }
}
