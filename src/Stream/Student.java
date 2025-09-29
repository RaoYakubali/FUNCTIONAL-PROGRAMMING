package Stream;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Student {

        String name;
        int marks;

        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return name + " (" + marks + ")";
        }
        public static void main(String[] args) {

            List<Student> students = Arrays.asList(
                    new Student("Rahul", 45),
                    new Student("Priya", 78),
                    new Student("Amit", 62),
                    new Student("Sneha", 30),
                    new Student("Vikas", 90)
            );

            // Pass Students (marks >= 50)
            List<Student> passed = students.stream()
                    .filter(s -> s.marks >= 50)
                    .collect(Collectors.toList());

            // Fail Students (marks < 50)
            List<Student> failed = students.stream()
                    .filter(s -> s.marks < 50)
                    .collect(Collectors.toList());

            System.out.println("All Students: " + students);
            System.out.println("Passed Students: " + passed);
            System.out.println("Failed Students: " + failed);
        }
    }



