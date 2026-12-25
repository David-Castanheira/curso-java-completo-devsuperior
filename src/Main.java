import entities.Product;
import util.PriceUpdate;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        products.add(new Product("TV", 900.00));
        products.add(new Product("Mouse", 50.00));
        products.add(new Product("Tablet", 350.50));
        products.add(new Product("HD Case", 80.90));

        products.forEach(new PriceUpdate());

        products.forEach(System.out::println);
    }
}