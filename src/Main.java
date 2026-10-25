import entities.Employee;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();
        String path = "C:\\Users\\david\\OneDrive\\Área de Trabalho\\names.txt";

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String employeeName = bufferedReader.readLine();
            while (employeeName != null) {
                String[] fields = employeeName.split(",");
                employees.add(new Employee(fields[0], Double.parseDouble(fields[1])));
                employeeName = bufferedReader.readLine();
            }
            Collections.sort(employees);
            for (Employee employee : employees) {
                System.out.println(employee.getName() + "," + employee.getSalary());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}