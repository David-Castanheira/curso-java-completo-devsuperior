package model.exceptions;

public class CheckOutAfterCheckInException extends RuntimeException {
    public CheckOutAfterCheckInException(String message) {
        super(message);
    }
}
