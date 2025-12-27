/**
 * Módulo: Enumeração e Composição
 */

import entities.Order;
import entities.enums.OrderStatus;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Order order = new Order(1080, new Date(), OrderStatus.PENDING_PAYMENT);
        System.out.println(order);

        OrderStatus os1 = OrderStatus.DELIVERED;
        OrderStatus os2 = OrderStatus.valueOf("DELIVERED"); // Converte uma string recebida para o respectivo valor do enum

        System.out.println("Enum: " + os1);
        System.out.println("String: " + os2);
    }
}