package model.exceptions;

public class AmountMoreThanBalanceException extends RuntimeException {
    public AmountMoreThanBalanceException(String message) {
        super(message);
    }
}
