import java.io.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the path of the file to read:");
        String filePath = scanner.nextLine();

        File path = new File(filePath);

        System.out.println("File Name: " + path.getName());
        System.out.println("Parent Name: " + path.getParent());
        System.out.println("Path Name: " + path.getPath());

        scanner.close();
    }
}