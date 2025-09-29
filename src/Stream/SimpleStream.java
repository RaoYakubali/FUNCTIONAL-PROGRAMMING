package Stream;

import java.util.Arrays;
import java.util.List;

public class SimpleStream {
        public static void main(String[] args) {

            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

            // Use Stream to filter even numbers and print them
            numbers.stream()
                    .filter(n -> n % 2 == 0)
                    .forEach(System.out::println);
        }
    }

