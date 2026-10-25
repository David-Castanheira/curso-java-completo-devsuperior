import entities.ComboDevice;
import entities.Printer;
import entities.Scanner;

public class Main {

    public static void main(String[] args) {

        Printer printer = new Printer("12345");
        printer.processDoc("My Document");
        printer.print("My Document");

        System.out.println();
        Scanner scanner = new Scanner("67890");
        scanner.processDoc("My Email");
        System.out.println("Scan result: " + scanner.scan());

        System.out.println();
        ComboDevice comboDevice = new ComboDevice("54321");
        comboDevice.processDoc("My dissertation");
        comboDevice.print("My dissertation");
        System.out.println("Combo scan result: " + comboDevice.scan());
    }
}