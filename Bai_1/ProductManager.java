package Bai_1;

import java.util.*;
import java.util.stream.Collectors;

public class ProductManager {
    private Map<Integer, Product> products = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public void addProduct() {
        System.out.print("Nhập ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // bỏ qua newline
        System.out.print("Nhập tên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập giá: ");
        double price = scanner.nextDouble();

        products.put(id, new Product(id, name, price));
        System.out.println("Thêm sản phẩm thành công!");
    }

    public void updateProduct() {
        System.out.print("Nhập ID cần sửa: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        if (products.containsKey(id)) {
            System.out.print("Nhập tên mới: ");
            String name = scanner.nextLine();
            System.out.print("Nhập giá mới: ");
            double price = scanner.nextDouble();

            products.put(id, new Product(id, name, price));
            System.out.println("Cập nhật thành công!");
        } else {
            System.out.println("Không tìm thấy sản phẩm!");
        }
    }

    public void deleteProduct() {
        System.out.print("Nhập ID cần xóa: ");
        int id = scanner.nextInt();
        if (products.remove(id) != null) {
            System.out.println("Xóa thành công!");
        } else {
            System.out.println("Không tìm thấy sản phẩm!");
        }
    }

    public void showProducts() {
        products.values().forEach(System.out::println);
    }

    public void filterProducts() {
        List<Product> filtered = products.values().stream()
                .filter(p -> p.getPrice() > 100)
                .collect(Collectors.toList());
        filtered.forEach(System.out::println);
    }

    public void totalPrice() {
        double sum = products.values().stream()
                .mapToDouble(Product::getPrice)
                .sum();
        System.out.println("Tổng giá trị sản phẩm: " + sum);
    }
}

