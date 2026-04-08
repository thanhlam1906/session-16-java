package Bai_3;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ChatService chatService = new ChatService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Gửi tin nhắn");
            System.out.println("2. Xem lịch sử chat");
            System.out.println("3. Lọc tin nhắn theo người gửi");
            System.out.println("4. Lọc tin nhắn theo ngày (dd/MM/yyyy)");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập tên người gửi: ");
                    String sender = scanner.nextLine();
                    System.out.print("Nhập nội dung: ");
                    String content = scanner.nextLine();
                    chatService.sendMessage(sender, content);
                    System.out.println("Tin nhắn đã được gửi!");
                    break;

                case 2:
                    List<Message> history = chatService.getHistory();
                    if (history.isEmpty()) {
                        System.out.println("Chưa có tin nhắn nào.");
                    } else {
                        history.forEach(System.out::println);
                    }
                    break;

                case 3:
                    System.out.print("Nhập tên người gửi cần lọc: ");
                    String filterSender = scanner.nextLine();
                    List<Message> filteredBySender = chatService.filterBySender(filterSender);
                    if (filteredBySender.isEmpty()) {
                        System.out.println("Không có tin nhắn nào từ " + filterSender);
                    } else {
                        filteredBySender.forEach(System.out::println);
                    }
                    break;

                case 4:
                    System.out.print("Nhập ngày (dd/MM/yyyy): ");
                    String dateInput = scanner.nextLine();
                    List<Message> filteredByDate = chatService.filterByDate(dateInput);
                    if (filteredByDate.isEmpty()) {
                        System.out.println("Không có tin nhắn nào trong ngày " + dateInput);
                    } else {
                        filteredByDate.forEach(System.out::println);
                    }
                    break;

                case 5:
                    System.out.println("Thoát chương trình.");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}

