package ru.student.inventory;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in, java.nio.charset.Charset.forName("IBM866"));

        inventory.addProduct(new Product("Ноутбук", 65000.0, 5));
        inventory.addProduct(new Product("Мышь", 1200.0, 15));
        inventory.addProduct(new Product("Клавиатура", 2500.0, 8));

        boolean running = true;
        while (running) {
            System.out.println("\n=== УЧЁТ ТОВАРОВ ===");
            System.out.println("1. Показать товары");
            System.out.println("2. Добавить товар");
            System.out.println("3. Изменить количество");
            System.out.println("4. Удалить товар");
            System.out.println("5. Показать общую стоимость склада");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    inventory.showProducts();
                    break;
                case "2":
                    System.out.print("Название: ");
                    String name = scanner.nextLine();
                    System.out.print("Цена: ");
                    double price = readDouble(scanner);
                    System.out.print("Количество: ");
                    int quantity = readInt(scanner);
                    if (price < 0 || quantity < 0 || name.isBlank()) {
                        System.out.println("Ошибка: проверьте введённые данные.");
                    } else {
                        inventory.addProduct(new Product(name, price, quantity));
                        System.out.println("Товар добавлен.");
                    }
                    break;
                case "3":
                    System.out.print("Название товара: ");
                    String updateName = scanner.nextLine();
                    System.out.print("Новое количество: ");
                    int newQuantity = readInt(scanner);
                    if (newQuantity < 0) {
                        System.out.println("Количество не может быть отрицательным.");
                    } else if (inventory.updateQuantity(updateName, newQuantity)) {
                        System.out.println("Количество обновлено.");
                    } else {
                        System.out.println("Товар не найден.");
                    }
                    break;
                case "4":
                    System.out.print("Название товара для удаления: ");
                    if (inventory.removeProduct(scanner.nextLine())) {
                        System.out.println("Товар удалён.");
                    } else {
                        System.out.println("Товар не найден.");
                    }
                    break;
                case "5":
                    System.out.printf("Общая стоимость товаров: %.2f руб.%n",
                            inventory.getTotalValue());
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Неизвестная команда.");
            }
        }
        scanner.close();
        System.out.println("Работа программы завершена.");
    }

    private static int readInt(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static double readDouble(Scanner scanner) {
        try {
            return Double.parseDouble(scanner.nextLine().replace(',', '.'));
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
