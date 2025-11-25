package streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class IntermediateOps {
    public static void main(String[] args) {
        // Intermediate Operations transform a stream into another stream
        // Intermediate operations are lazy, means they don't execute until the terminal operation is invoked.

        // 1. Filter
        List<String> list = Arrays.asList("Ram", "Shyam", "Ghanshyam", "Ram");
        Stream<String> filteredStream = list.stream().filter(x -> x.contains("yam"));
        // till this no filtering is done because of no terminal operation.
        long count = list.stream().filter(x->x.contains("yam")).count();
        System.out.println(count);

        // 2. Map
        Stream<String> stringStream = list.stream().map(String::toUpperCase);

        // 3. sorted
        Stream<String> sorted = list.stream().sorted();
        Stream<String> sortedStreamUsingComparator = list.stream().sorted((a, b) -> a.length() - b.length());

        // 4. distinct
        System.out.println(list.stream().filter(x->x.startsWith("R")).distinct().count());

        // 5. limit
        System.out.println(Stream.iterate(2, x-> x+2).limit(10).count());

        // 6. skip
        Stream.iterate(2, x-> x+2).skip(10).limit(10).forEach(System.out::println);

    }
}
