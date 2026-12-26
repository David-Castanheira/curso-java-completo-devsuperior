import entities.Product;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        List<Product> products = new ArrayList<>();

        products.add(new Product("Tv", 900.00));
        products.add(new Product("Mouse", 50.00));
        products.add(new Product("Tablet", 350.50));
        products.add(new Product("HD Case", 80.90));

        Function<Product, String> function = product -> product.getName().toUpperCase();

        List<String> names = products.stream()
                .map(function)
                .collect(Collectors.toList());

        names.forEach(System.out::println);
    }
}