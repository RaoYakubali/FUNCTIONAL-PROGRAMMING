package FilterAlphabet;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AlphabetWithFilter {
        public static void main(String[] args) {
            List<String> names = Arrays.asList("Ali", "Yakub", "Aslam", "Rahul", "Aman");

            // filter names that start with "A"
            List<String> aNames = names.stream()
                    .filter(name -> name.startsWith("A"))
                    .collect(Collectors.toList());

            System.out.println("Names starting with A: " + aNames);
        }
    }


