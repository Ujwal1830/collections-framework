package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CreateStream {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "bob");
        //1. List -> Stream
        Stream<String> stream = names.stream();
        //2. Array -> Stream
        String[] arr = {"Alice", "Bob"};
        Stream<String> stream1 = Arrays.stream(arr);

        Stream<Integer> stream2 = Stream.of(1, 2, 3, 4, 5);

        Stream<Double> generateStream = Stream.generate(Math::random).limit(10);

        Stream<Integer> iterateStream = Stream.iterate(1, x -> x + 1).limit(10);
    }
}
