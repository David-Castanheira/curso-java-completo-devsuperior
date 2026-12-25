package entities;

public class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Função estática precisa receber como parâmetro o objeto
    public static boolean staticFilterProduct(Product product) {
        return product.getPrice() >= 100.0;
    }

    // Usa como referência o próprio objeto, não precisa receber como parâmetro
    public boolean nonStaticFilterProduct() {
        return price >= 100.0;
    }

    @Override
    public String toString() {
        return "Product {" +
                "name='" + name + '\'' +
                ", price=" + String.format("%.2f", price)
                + '}';
    }
}
