package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class FindAverageOfAllNumbersInList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,3,4,5,6,7,10);
        double average = list.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
        System.out.println(average);
    }
}
