package Bai_2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class EventManager {
    private List<Event> events = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public void addEvent() {
        try {
            System.out.print("Nhập tên sự kiện: ");
            String name = scanner.nextLine();

            System.out.print("Nhập thời gian bắt đầu (dd/MM/yyyy HH:mm): ");
            String startStr = scanner.nextLine();
            LocalDateTime start = LocalDateTime.parse(startStr, formatter);

            System.out.print("Nhập thời gian kết thúc (dd/MM/yyyy HH:mm): ");
            String endStr = scanner.nextLine();
            LocalDateTime end = LocalDateTime.parse(endStr, formatter);

            events.add(new Event(name, start, end));
            System.out.println("Thêm sự kiện thành công!");
        } catch (DateTimeParseException e) {
            System.out.println("Sai định dạng ngày giờ! Vui lòng nhập lại.");
        }
    }

    public void checkEventStatus() {
        LocalDateTime now = LocalDateTime.now();
        for (Event e : events) {
            if (now.isBefore(e.getStartDate())) {
                System.out.println(e.getName() + " - Sắp tới");
            } else if (now.isAfter(e.getEndDate())) {
                System.out.println(e.getName() + " - Đã qua");
            } else {
                System.out.println(e.getName() + " - Đang diễn ra");
            }
        }
    }

    public void showEvents() {
        events.forEach(System.out::println);
    }
}

