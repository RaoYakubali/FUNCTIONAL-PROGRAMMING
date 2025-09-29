package Optional;

import java.util.Optional;

public class SimpleOptional {
        public static void main(String[] args) {
            // Optional value
            Optional<String> name = Optional.ofNullable("Yakub");

            // Agar value hai toh print karo warna "No Name"
            System.out.println(name.orElse("No Name"));
        }
    }


