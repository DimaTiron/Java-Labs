package task33;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        // 1. Integer
        List<Integer> ints = new ArrayList<>(Arrays.asList(42, 7, 19, 1, 100));
        new GenericInsertionSort<Integer>().sort(ints);
        System.out.println("Integer: " + ints);

        // 2. String
        List<String> strings = new ArrayList<>(Arrays.asList("Vasya", "Anton", "Antonio", "Boris"));
        new GenericInsertionSort<String>().sort(strings);
        System.out.println("String: " + strings);

        // 3. LocalDateTime
        List<LocalDateTime> dates = new ArrayList<>(Arrays.asList(
                LocalDateTime.of(2026, 12, 3, 18, 0),
                LocalDateTime.of(2025, 1, 15, 10, 30),
                LocalDateTime.of(2026, 5, 20, 12, 0)
        ));
        new GenericInsertionSort<LocalDateTime>().sort(dates);
        System.out.println("LocalDateTime: " + dates);

        // 4. Student
        List<Student> students = new ArrayList<>(Arrays.asList(
                new Student("Vasya", 21),
                new Student("Vasya", 19),
                new Student("Anton", 22),
                new Student("Antonio", 23)
        ));
        new GenericInsertionSort<Student>().sort(students);
        System.out.println("Student: " + students);

        // 5. UUID
        List<UUID> uuids = new ArrayList<>(Arrays.asList(
                UUID.fromString("f47ac10b-58cc-4372-a567-0e02b2c3d479"),
                UUID.fromString("123e4567-e89b-12d3-a456-426614174000"),
                UUID.fromString("9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d")
        ));
        new GenericInsertionSort<UUID>().sort(uuids);
        System.out.println("UUID: " + uuids);
    }
}
