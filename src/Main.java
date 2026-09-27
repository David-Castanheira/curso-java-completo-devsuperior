import java.io.*;

public class Main {

    public static void main(String[] args) {

        // Criar o arquivo .csv com todas as informações necessárias
        String[] items = new String[] {"TV LED,1290.99,1", "Video Game Chair,350.50,3", "Iphone X,900.00,2", "Samsung Galaxy S10,850.00,1"};

        // Adicionar o caminho do arquivo criado
        String path = ("C:\\Users\\david\\Downloads\\items.csv");

        // Criar uma subpasta chamada "out"
        String outPath = ("C:\\Users\\david\\Downloads\\out");
        File outDirectory = new File(outPath);

        // Gerar um novo arquivo .csv chamado "summary.csv"
        // Essa pasta deve ser criada a partir da pasta original do arquivo .csv
        // O arquivo "summary.csv" deve conter apenas o nome e o valor total de cada item
        File summaryFile = new File(outDirectory, "summary.csv");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(summaryFile))) {
            try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
                String line = reader.readLine();
                while (line != null) {
                    for (String item : items) {
                        if (item.equals(line)) {
                            String[] fields = item.split(",");
                            String name = fields[0];
                            double price = Double.parseDouble(fields[1]);
                            int quantity = Integer.parseInt(fields[2]);
                            double total = price * quantity;
                            writer.write(name + "," + total);
                            writer.newLine();
                        }
                    }
                    line = reader.readLine();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}