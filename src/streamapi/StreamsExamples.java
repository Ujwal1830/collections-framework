package streamapi;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsExamples {
    public static void main(String[] args) {

        // 1. Collecting Names by length
        List<String> l1 = Arrays.asList("Anna", "Bob", "Alexander", "Brain", "Alice");
        System.out.println(l1.stream().collect(Collectors.groupingBy(String::length)));

        // 2. counting word occurrences
        String sentence = "hello world hello java world";
        Map<String, Long> collectWords = Arrays
                .stream(sentence.split(" "))
                .collect(Collectors.groupingBy(
                        Function.identity(), Collectors.counting()
                ));
        System.out.println(collectWords);

        // 3. Partitioning even and odd numbers
        Stream<Integer> integerStream = Stream.iterate(1, x -> x + 1).limit(50);
        System.out.println(integerStream.collect(Collectors.partitioningBy(x->x%2==0)));

        // 4. Summing values in a Map
        Map<String, Integer> items = new HashMap<>();
        items.put("Apple", 10);
        items.put("Banana", 20);
        items.put("Orange", 30);
        System.out.println(items.values().stream().collect(Collectors.summingInt(x->x)));
        System.out.println(items.values().stream().mapToInt(x -> x).sum());
        System.out.println(items.values().stream().reduce(Integer:: sum).get());

        // 5. Creating a Map from Stream Elements based on length
        List<String> fruits = Arrays.asList("Apple", "Banana", "Cherry", "Chiku", "PineApple");
        System.out.println(fruits.stream()
                .collect(Collectors.toMap(
                        String::toUpperCase,
                        String::length
                )));

        // 6. Words Frequency in List
        List<String> words = Arrays.asList("Apple", "Banana", "Cherry", "Chiku", "PineApple", "Cherry", "Chiku", "PineApple");
        Map<String, Integer> collectMap = words.stream().collect(Collectors.toMap(
                x -> x,
                v -> 1,
                Integer::sum
        ));
        System.out.println(collectMap);

        Map<String, Long> collectStringLongMap = words.stream().collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ));
        System.out.println(collectStringLongMap);


    }
}
