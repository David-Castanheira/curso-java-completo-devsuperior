import entities.Product;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        products.add(new Product("TV", 3000.00));
        products.add(new Product("Notebook", 5000.00));
        products.add(new Product("Tablet", 2500.00));

        Comparator<Product> comparator = Comparator.comparing(p -> p.getName().toUpperCase());

        products.sort(comparator);

        for (Product product : products) {
            System.out.println(product);
        }
    }
}