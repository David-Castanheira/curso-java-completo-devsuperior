import entities.Circle;
import entities.Rectangle;
import services.ShapeService;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<ShapeService> shapes = new ArrayList<>();
        shapes.add(new Rectangle(3.0, 2.0));
        shapes.add(new Circle(2.0));

        List<Circle> circles = new ArrayList<>();
        circles.add(new Circle(2.0));
        circles.add(new Circle(3.0));

        System.out.println("Total area: " + totalArea(circles));
    }

    public static double totalArea(List<? extends ShapeService> list) {
        double sum = 0.0;
        for (ShapeService shape : list) {
            sum += shape.area();
        }
        return sum;
    }
}