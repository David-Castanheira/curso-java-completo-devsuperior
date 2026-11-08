import entities.Product;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Map<Product, Double> stock = new HashMap<>();

        Product p1 = new Product("TV", 4000.00);
        Product p2 = new Product("Notebook", 3500.00);
        Product p3 = new Product("Tablet", 2000.00);

        stock.put(p1, 10000.00);
        stock.put(p2, 20000.00);
        stock.put(p3, 15000.00);

        Product ps = new Product("TV", 4000.00);

        System.out.println("Contains 'ps' key: " + stock.containsKey(ps));
    }
}