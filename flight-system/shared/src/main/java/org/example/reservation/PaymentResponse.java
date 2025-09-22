package org.example.reservation;

import java.io.Serializable;

public class PaymentResponse implements Serializable {

    private final boolean success;
    private final String message;

    public PaymentResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}
