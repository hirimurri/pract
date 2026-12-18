package ru.student.inventory;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void showProducts() {
        if (products.isEmpty()) {
            System.out.println("Список товаров пуст.");
            return;
        }
        System.out.println("\nСписок товаров:");
        for (Product product : products) {
            System.out.printf("%s | цена: %.2f руб. | количество: %d | сумма: %.2f руб.%n",
                    product.getName(), product.getPrice(),
                    product.getQuantity(), product.getTotalPrice());
        }
    }

    public boolean updateQuantity(String name, int quantity) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                product.setQuantity(quantity);
                return true;
            }
        }
        return false;
    }

    public boolean removeProduct(String name) {
        return products.removeIf(p -> p.getName().equalsIgnoreCase(name));
    }

    public double getTotalValue() {
        double total = 0;
        for (Product product : products) {
            total += product.getTotalPrice();
        }
        return total;
    }
}
