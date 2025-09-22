package org.example.reservation;

import java.io.Serializable;

public class PaymentRequest implements Serializable{
    private final String reservationId;

    public PaymentRequest(String reservationId) {
        this.reservationId = reservationId;
    }

    public String getReservationId() {
        return reservationId;
    }

}
