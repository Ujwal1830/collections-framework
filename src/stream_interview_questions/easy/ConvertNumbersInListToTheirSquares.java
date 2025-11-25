package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class ConvertNumbersInListToTheirSquares {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> listOfSquares = list.stream()
                .map(x -> x * x)
                .toList();
        System.out.println(listOfSquares);
    }
}
