package Bai_4;

import java.util.List;

public class ProductProcessorImpl implements ProductProcessor {
    @Override
    public double calculateTotalValue(List<Product> products) {
        // Dùng Stream API để tính tổng giá trị sản phẩm
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }
}
