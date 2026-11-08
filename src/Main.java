import entities.Course;
import entities.Instructor;
import entities.User;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Set<Instructor> courseA = new HashSet<>();
        Set<Instructor> courseB = new HashSet<>();
        Set<Instructor> courseC = new HashSet<>();

        System.out.print("How many students for course A? ");
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            Integer number = scanner.nextInt();
            courseA.add(new Instructor(new Course("Course A", new User(number)), new User(number)));
        }

        System.out.print("How many students for course B? ");
        n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            Integer number = scanner.nextInt();
            courseB.add(new Instructor(new Course("Course B", new User(number)), new User(number)));
        }

        System.out.print("How many students for course C? ");
        n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            Integer number = scanner.nextInt();
            courseC.add(new Instructor(new Course("Course C", new User(number)), new User(number)));
        }

        Set<Instructor> total = new HashSet<>(courseA);
        total.addAll(courseB);
        total.addAll(courseC);

        System.out.print("Total students: " + total.size());

        scanner.close();
    }
}