import java.util.*;
import java.util.stream.*;

public class StreamPractice {
    public static void main(String[] args) {

        // ── Sample data ──────────────────────────────────────────────────────
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 4, 7, 2);

        List<String> words = Arrays.asList("apple", "banana", "avocado", "cherry",
                                           "apricot", "blueberry", "almond");

        List<Student> students = Arrays.asList(
            new Student("Alice",   "CS-101", 3.8),
            new Student("Bob",     "CS-102", 2.9),
            new Student("Carol",   "CS-101", 3.6),
            new Student("David",   "CS-103", 3.2),
            new Student("Eve",     "CS-102", 3.9),
            new Student("Frank",   "CS-103", 2.7),
            new Student("Grace",   "CS-101", 3.7),
            new Student("Hank",    "CS-102", 3.5),
            new Student("Ivy",     "CS-103", 3.85),
            new Student("Jack",    "CS-101", 2.4)
        );

        // ── Task 1: Filter even numbers ──────────────────────────────────────
        System.out.println("=== Task 1: Even Numbers ===");
        List<Integer> evens = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println(evens);

        // ── Task 2: Convert strings to uppercase ─────────────────────────────
        System.out.println("\n=== Task 2: Uppercase Strings ===");
        List<String> uppercased = words.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        System.out.println(uppercased);

        // ── Task 3: Count strings starting with a specific letter ────────────
        System.out.println("\n=== Task 3: Count strings starting with 'a' ===");
        long countA = words.stream()
            .filter(w -> w.startsWith("a"))
            .count();
        System.out.println("Count: " + countA);

        // ── Task 4: Sort numbers in descending order ─────────────────────────
        System.out.println("\n=== Task 4: Sorted Descending ===");
        List<Integer> sortedDesc = numbers.stream()
            .sorted(Comparator.reverseOrder())
            .collect(Collectors.toList());
        System.out.println(sortedDesc);

        // ── Task 5: Maximum and minimum number ──────────────────────────────
        System.out.println("\n=== Task 5: Max and Min ===");
        int max = numbers.stream()
            .mapToInt(Integer::intValue)
            .max()
            .getAsInt();
        int min = numbers.stream()
            .mapToInt(Integer::intValue)
            .min()
            .getAsInt();
        System.out.println("Max: " + max + ", Min: " + min);

        // ── Task 6: Remove duplicates ────────────────────────────────────────
        System.out.println("\n=== Task 6: Remove Duplicates ===");
        List<Integer> distinct = numbers.stream()
            .distinct()
            .collect(Collectors.toList());
        System.out.println(distinct);

        // ── Task 7: Concatenate strings into comma-separated string ──────────
        System.out.println("\n=== Task 7: Comma-Separated String ===");
        String joined = words.stream()
            .collect(Collectors.joining(", "));
        System.out.println(joined);

        // ── Task 8: Group students by group field ────────────────────────────
        System.out.println("\n=== Task 8: Students Grouped by Group ===");
        Map<String, List<Student>> grouped = students.stream()
            .collect(Collectors.groupingBy(Student::getGroup));
        grouped.forEach((group, list) -> {
            System.out.println(group + ":");
            list.forEach(s -> System.out.println("  " + s));
        });

        // ── Task 9: Average GPA of all students ──────────────────────────────
        System.out.println("\n=== Task 9: Average GPA ===");
        double avgGpa = students.stream()
            .mapToDouble(Student::getGpa)
            .average()
            .getAsDouble();
        System.out.printf("Average GPA: %.2f%n", avgGpa);

        // ── Task 10: First 3 students with GPA > 3.5 ────────────────────────
        System.out.println("\n=== Task 10: First 3 Students with GPA > 3.5 ===");
        List<Student> top3 = students.stream()
            .filter(s -> s.getGpa() > 3.5)
            .limit(3)
            .collect(Collectors.toList());
        top3.forEach(System.out::println);

        // ── Task 11: Count students with GPA > 3.5 ───────────────────────────
        System.out.println("\n=== Task 11: Count of Students with GPA > 3.5 ===");
        long highGpaCount = students.stream()
            .filter(s -> s.getGpa() > 3.5)
            .count();
        System.out.println("Count: " + highGpaCount);
    }
}
