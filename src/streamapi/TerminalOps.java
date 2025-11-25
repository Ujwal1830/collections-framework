package streamapi;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TerminalOps {
    public static void main(String[] args) {
        // Terminal Operations means we want to evaluate result from the stream.

        List<Integer> list = Arrays.asList(1,2,3,4,5,6);

        // 1. collect
        list.stream().skip(1).collect(Collectors.toList());
        list.stream().skip(1).toList();

        // 2. forEach
        list.stream().forEach(System.out::println);

        // 3. reduce
        Optional<Integer> sumInteger = list.stream().reduce((x, y) -> x + y);
        Optional<Integer> maxInteger = list.stream().reduce(Integer::max);
        System.out.println(sumInteger);
        System.out.println(maxInteger);

        // 4. count

        // 5. anyMatch, allMatch, noneMatch
        System.out.println(list.stream().anyMatch(x->x%2==0));
        System.out.println(list.stream().allMatch(x->x>0));
        System.out.println(list.stream().noneMatch(x->x<0));

        // 6. findFirst, findAny
        System.out.println(list.stream().findFirst().get());
        System.out.println(list.stream().findAny().get());


        // Examples

        // 1. Filtering and collecting names
        List<String> names = Arrays.asList("Ujwal", "Kartik", "Shivam", "Kiran");
        System.out.println(names.stream().filter(x-> x.length() > 5).toList());

        // 2. Squaring and Sorting numbers and second highest
        List<Integer> numbers = Arrays.asList(5, 2, 3, 1, 6, 17, 23);
        System.out.println(numbers.stream().map(x->x*x).sorted().toList());
        System.out.println("second highest :: "+numbers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get());

        // 3. Summing values
        List<Integer> integers = Arrays.asList(1,2,3,4,5,6,7,8,9);
        System.out.println(integers.stream().reduce(Integer:: sum).get());

        // 4. Counting occurrences of a character
        String sentence = "Hello World";
        System.out.println(sentence.chars().filter(x->x=='l').count());

        // 5. Find the second highest occurred character in String
        String string = "Hello world";
        Map<Character, Long> charFrequency = string.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(charFrequency.entrySet().stream().sorted(Map.Entry.<Character, Long>comparingByValue().reversed()).skip(1).findFirst().get());


    }
}
