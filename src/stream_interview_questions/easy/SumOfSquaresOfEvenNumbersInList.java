package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class SumOfSquaresOfEvenNumbersInList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Integer sumOfSquareOfEven = list.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x * x)
                .reduce(Integer::sum)
                .get();
        System.out.println(sumOfSquareOfEven);
    }
}
