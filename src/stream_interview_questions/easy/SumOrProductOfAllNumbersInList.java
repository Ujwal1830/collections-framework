package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class SumOrProductOfAllNumbersInList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5);
        Integer sum = list.stream()
                .reduce((a,b)->a+b).get();
        System.out.println(sum);
        Integer mul = list.stream()
                .reduce((a,b)->a*b).get();
        System.out.println(mul);
    }
}
