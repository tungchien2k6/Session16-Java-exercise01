import java.util.*;

public class Main {
    private static HashMap<Integer, Product> productMap = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = getValidChoice();

            switch (choice) {
                case 1: addProduct(); break;
                case 2: editProduct(); break;
                case 3: deleteProduct(); break;
                case 4: displayProducts(); break;
                case 5: filterProducts(); break;
                case 6: totalValue(); break;
                case 0:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Product Management System ---");
        System.out.println("1. Add Product");
        System.out.println("2. Edit Product");
        System.out.println("3. Delete Product");
        System.out.println("4. Display Products");
        System.out.println("5. Filter Products (Price > 100)");
        System.out.println("6. Total Value of Products");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getValidChoice() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Vui lòng nhập số: ");
            }
        }
    }

    private static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (productMap.containsKey(id)) {
            System.out.println("ID already exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Product Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        Product product = new Product(id, name, price);
        productMap.put(id, product);
        System.out.println("Product added successfully.");
    }

    private static void editProduct() {
        System.out.print("Enter Product ID to edit: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (!productMap.containsKey(id)) {
            System.out.println("Product not found.");
            return;
        }

        System.out.print("Enter new Product Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new Product Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        Product p = productMap.get(id);
        p.setName(name);
        p.setPrice(price);
        System.out.println("Product updated successfully.");
    }

    private static void deleteProduct() {
        System.out.print("Enter Product ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (productMap.remove(id) != null) {
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void displayProducts() {
        if (productMap.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        System.out.println("Products List:");
        for (Product p : productMap.values()) {
            System.out.println(p);
        }
    }

    private static void filterProducts() {
        System.out.println("Products with price greater than 100:");
        boolean found = false;
        for (Product p : productMap.values()) {
            if (p.getPrice() > 100) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found with price > 100.");
        }
    }

    private static void totalValue() {
        double total = productMap.values().stream()
                .mapToDouble(Product::getPrice)
                .sum();
        System.out.printf("Total value of products: %.1f%n", total);
    }
}