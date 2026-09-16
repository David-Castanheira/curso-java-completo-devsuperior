package model.exceptions;

public class AmountMoreThanWithdrawLimitException extends RuntimeException {
    public AmountMoreThanWithdrawLimitException(String message) {
        super(message);
    }
}
