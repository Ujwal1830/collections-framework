package streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApiDemo {
    public static void main(String[] args) {
        // First Introduced in Java 8.0.0.
        // Process data into functional and declarative manner.
        // Simplify Data processing.
        // Embrace Functional Programming.
        // Improve readability and maintainability
        // Enable easy parallelism.

        // Example:: find Even number in List
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        System.out.println(numbers.stream().filter(x-> x%2 == 0).count());

        // Multiple ways of creating "Stream"
        // 1. From Collection
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Stream<Integer> stream = list.stream();

        // 2. From Arrays
        Integer[] arr = {1, 3, 4, 6};
        Stream<Integer> stream1 = Arrays.stream(arr);

        // 3. Using Stream.of()
        Stream<String> stream2 = Stream.of("a", "b");

        // 4. Infinite Stream
        Stream.generate(() -> 1);
        Stream.iterate(2, x -> x + 2);

    }
}
