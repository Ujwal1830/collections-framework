package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class SquareEvenNumbersFromList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> squaresOfEven = list.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x * x)
                .toList();
        System.out.println(squaresOfEven);
    }
}
