import entities.Client;

public class Main {

    public static void main(String[] args) {
        Client c1 = new Client("Maria", "maria@gmail.com");
        Client c2 = new Client("Maria", "maria@gmail.com");

        //String s1 = new String("Test"); Compara referências de memória, não o conteúdo dos objetos
        //String s2 = new String("Test");
        String s1 = "Test";
        String s2 = "Test";

        System.out.println(c1.hashCode());
        System.out.println(c2.hashCode());
        System.out.println(c1.equals(c2));
        System.out.println(c1 == c2); // Compara referências de memória, não o conteúdo dos objetos
        System.out.println(s1 == s2); // Realiza um tratamento especial para Strings, comparando o conteúdo dos objetos
    }
}