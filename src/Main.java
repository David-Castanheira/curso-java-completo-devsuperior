import entities.Product;

import java.util.*;
import java.util.function.Consumer;

public class Main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        List<Product> products = new ArrayList<>();

        products.add(new Product("TV", 900.00));
        products.add(new Product("Mouse", 50.00));
        products.add(new Product("Tablet", 350.50));
        products.add(new Product("HD Case", 80.90));

        double factor = 1.1;

        Consumer<Product> consumer = p -> p.setPrice(p.getPrice() * factor);

        products.forEach(consumer);

        products.forEach(System.out::println);
    }
}