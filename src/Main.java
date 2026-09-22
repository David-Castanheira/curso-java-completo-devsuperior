import java.io.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the folder path of the file to read:");
        String folderPath = scanner.nextLine();

        File path = new File(folderPath);

        File[] folders = path.listFiles(File :: isDirectory);
        System.out.println("Folders: ");
        for (File folder : folders) {
            System.out.println(folder.getName());
        }

        System.out.println("------------------------------");

        File[] files = path.listFiles(File :: isFile);
        System.out.println("Files: ");
        for (File file : files) {
            System.out.println(file.getName());
        }

        boolean success = new File(folderPath + "\\subdir").mkdir();
        System.out.println("Subdirectory created successfully: " + success);

        scanner.close();
    }
}