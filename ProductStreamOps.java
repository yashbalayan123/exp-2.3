import java.util.*;
import java.util.stream.*;
import java.util.Comparator;

class Product {
    String name;
    double price;
    String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String toString() {
        return name + " | Price: " + price + " | Category: " + category;
    }
}

public class ProductStreamOps {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 55000, "Electronics"),
            new Product("Phone", 30000, "Electronics"),
            new Product("Table", 4500, "Furniture"),
            new Product("Chair", 2500, "Furniture"),
            new Product("Book", 500, "Stationery"),
            new Product("Pen", 50, "Stationery")
        );

        System.out.println("Products grouped by category:");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, list) -> {
            System.out.println(cat + " -> " + list);
        });

        System.out.println("\nMost expensive product in each category:");
        Map<String, Optional<Product>> maxByCategory = products.stream()
                .collect(Collectors.groupingBy(p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))));
        maxByCategory.forEach((cat, prod) -> {
            System.out.println(cat + " -> " + prod.get());
        });

        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of all products: " + avgPrice);
    }
}