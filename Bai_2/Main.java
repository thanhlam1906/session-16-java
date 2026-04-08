package Bai_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EventManager manager = new EventManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Thêm sự kiện");
            System.out.println("2. Kiểm tra trạng thái sự kiện");
            System.out.println("3. Hiển thị danh sách sự kiện");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // bỏ qua newline
            switch (choice) {
                case 1 -> manager.addEvent();
                case 2 -> manager.checkEventStatus();
                case 3 -> manager.showEvents();
                case 0 -> {
                    System.out.println("Thoát chương trình.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}

