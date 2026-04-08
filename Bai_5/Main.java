package Bai_5;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("An", "IT", 8.5),
                new Student("Bình", "Kinh tế", 7.2),
                new Student("Chi", "IT", 9.0),
                new Student("Dũng", "Luật", 6.8),
                new Student("Hà", "Kinh tế", 8.0),
                new Student("Lan", "IT", 7.5),
                new Student("Minh", "Luật", 7.9),
                new Student("Ngọc", "Ngôn ngữ", 8.1),
                new Student("Phúc", "Ngôn ngữ", 6.5),
                new Student("Quân", "IT", 8.7)
        );

        Map<String, Long> statistics = students.stream()
                .collect(Collectors.groupingBy(Student::getMajor, Collectors.counting()));

        List<Map.Entry<String, Long>> sortedStats = statistics.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .collect(Collectors.toList());

        System.out.println("=== Thống kê số lượng sinh viên theo chuyên ngành ===");
        sortedStats.forEach(entry ->
                System.out.println("Chuyên ngành: " + entry.getKey() + " - Số lượng: " + entry.getValue())
        );
    }
}
