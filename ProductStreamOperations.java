import java.util.*;
import java.util.stream.*;

class Product {
    String category;
    String name;
    double price;

    Product(String category, String name, double price) {
        this.category = category;
        this.name = name;
        this.price = price;
    }
}

public class ProductStreamOperations {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Electronics", "Laptop", 80000),
                new Product("Electronics", "Mobile", 40000),
                new Product("Clothing", "Shirt", 2000),
                new Product("Clothing", "Jeans", 2500),
                new Product("Groceries", "Rice", 1000)
        );

        // Group by category
        System.out.println("Products grouped by category:");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, list) -> {
            System.out.println(cat + ":");
            list.forEach(p -> System.out.println("  " + p.name + " - " + p.price));
        });

        // Find most expensive product
        System.out.println("\nMost expensive product:");
        products.stream()
                .max(Comparator.comparingDouble(p -> p.price))
                .ifPresent(p -> System.out.println(p.name + " - " + p.price));

        // Average price per category
        System.out.println("\nAverage price per category:");
        Map<String, Double> avgPrice = products.stream()
                .collect(Collectors.groupingBy(p -> p.category,
                        Collectors.averagingDouble(p -> p.price)));
        avgPrice.forEach((cat, avg) -> System.out.println(cat + " - " + avg));
    }
}
