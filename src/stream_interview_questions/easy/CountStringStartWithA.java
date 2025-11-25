package stream_interview_questions.easy;

import java.util.Arrays;
import java.util.List;

public class CountStringStartWithA {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple", "Avacado", "Pineapple", "Banana", "Cherry", "Grapes", "Papaya");
        long fruitStartWithA = fruits.stream()
                .filter(fruit -> fruit.startsWith("A"))
                .count();
        System.out.println(fruitStartWithA);
    }
}
