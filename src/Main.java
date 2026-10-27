import services.PrintService;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        PrintService<Integer> service = new PrintService<>();

        System.out.print("How many value? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            Integer value = sc.nextInt();
            service.addValue(value);
        }

        service.print();
        System.out.println("First: " + service.first());

        sc.close();
    }
}