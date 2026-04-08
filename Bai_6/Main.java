package Bai_6;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order(1, "An", LocalDate.of(2025, 3, 15), LocalDate.of(2025, 3, 18)),
                new Order(2, "Bình", LocalDate.of(2025, 3, 16), null),
                new Order(3, "Chi", LocalDate.of(2025, 3, 17), LocalDate.of(2025, 3, 20)),
                new Order(4, "Dũng", LocalDate.of(2025, 3, 18), LocalDate.of(2025, 3, 22)),
                new Order(5, "Hà", LocalDate.of(2025, 3, 19), null)
        );

        List<Order> deliveredOrders = orders.stream()
                .filter(o -> o.getDeliveryDate().isPresent())
                .collect(Collectors.toList());

        List<Order> undeliveredOrders = orders.stream()
                .filter(o -> !o.getDeliveryDate().isPresent())
                .collect(Collectors.toList());

        LocalDate start = LocalDate.of(2025, 3, 17);
        LocalDate end = LocalDate.of(2025, 3, 23);
        long countDeliveredInRange = orders.stream()
                .filter(o -> o.getDeliveryDate()
                        .filter(d -> !d.isBefore(start) && !d.isAfter(end))
                        .isPresent())
                .count();

        // In kết quả
        System.out.println("=== Đơn hàng đã giao ===");
        printOrders(deliveredOrders);

        System.out.println("\n=== Đơn hàng chưa giao ===");
        printOrders(undeliveredOrders);

        System.out.println("\nSố đơn hàng đã giao từ " + start + " đến " + end + ": " + countDeliveredInRange);

        System.out.println("\n=== Tất cả đơn hàng ===");
        printOrders(orders);
    }

    private static void printOrders(List<Order> orders) {
        orders.forEach(o -> System.out.println(o.toDisplayString()));
    }
}

