import entities.Product;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static int compareProducts(Product p1, Product p2) {
        return p1.getPrice().compareTo(p2.getPrice());
    }

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("TV", 900.00));
        products.add(new Product("Notebook", 1200.00));
        products.add(new Product("Tablet", 450.00));

        products.sort(Main::compareProducts);

        products.forEach(System.out::println);
    }
}