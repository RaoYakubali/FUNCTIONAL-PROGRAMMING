package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamExample {

        public static void main(String[] args) {
            List<String> names = Arrays.asList("Yakub", "Ayesha", "Ali", "Zara", "Yasir");

            // Filter names that start with 'Y' and convert to uppercase
            List<String> filteredNames = names.stream()
                    .filter(name -> name.startsWith("Y"))
                    .map(String::toUpperCase)
                    .collect(Collectors.toList());

            System.out.println("Filtered Names: " + filteredNames);
        }
    }


