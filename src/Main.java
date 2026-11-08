import java.util.*;

public class Main {

    public static void main(String[] args) {
        Map<String, String> cookies = new TreeMap<>(); // Cria um mapa de cookies com chave e valor do tipo String e ordena em ordem alfabética por ser do tipo String

        // Adiciona um cookie com a chave e o valor
        cookies.put("username", "maria");
        cookies.put("email", "maria@gmail.com");
        cookies.put("phone", "11000000000");

        cookies.remove("email"); // Remove pela chave "email"
        cookies.put("phone", "11999999999"); // Não adiciona outro valor ao mapa, e sim, atualiza o valor do cookie com a chave "phone"

        System.out.println("Contains 'phone' key: " + cookies.containsKey("phone")); // Verifica se existe a chave "phone" no mapa
        System.out.println("Phone number: " + cookies.get("phone")); // Retorna o valor do cookie com a chave "phone"
        System.out.println("Email: " + cookies.get("email")); // Retorna null, pois o cookie com a chave "email" foi removido
        System.out.println("Size: " + cookies.size()); // Retorna o tamanho do mapa, ou seja, a quantidade de cookies armazenados

        System.out.println();
        System.out.println("ALL COOKIES: ");
        for (String key : cookies.keySet()) {
            System.out.println(key + ": " + cookies.get(key));
        }
    }
}