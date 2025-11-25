package stream_interview_questions.intermediate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionNumbersInEvenOddList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,3,4,5,6,7,10);
        Map<Boolean, List<Integer>> partition = list.stream()
                .collect(Collectors.partitioningBy(
                        x -> x % 2 == 0
                ));
        System.out.println(partition);
    }
}
