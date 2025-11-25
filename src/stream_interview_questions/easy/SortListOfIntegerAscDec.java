package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortListOfIntegerAscDec {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(3,4,5,1,2,3,4,5,6,7,8,9,6,7,10);
        List<Integer> asc = list.stream()
                .distinct()
                .sorted()
                .toList();
        System.out.println(asc);
        List<Integer> desc = list.stream()
                .distinct()
//                .sorted((a,b)->b-a)
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(desc);
    }
}
