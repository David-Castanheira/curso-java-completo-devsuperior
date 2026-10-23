package entities;

import interfaces.OnlinePaymentService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Installment implements OnlinePaymentService {

    private LocalDate dueDate;
    private Double amount;

    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Installment() {
    }

    public Installment(LocalDate dueDate, Double amount) {
        this.dueDate = dueDate;
        this.amount = amount;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    @Override
    public Double interest(Double amount, Integer months) {
        return amount * 0.01 * months;
    }

    @Override
    public Double paymentFee(Double amount) {
        return amount * 0.02;
    }

    @Override
    public String toString() {
        return dueDate.format(dateTimeFormatter) + " - " + String.format("%.2f", amount);
    }
}
