package org.example.reservation;

import java.io.Serializable;

public class ReservationResponse implements Serializable {

    private final boolean success;
    private final String reservationID;
    private final String message;

    public ReservationResponse(boolean success, String reservationID, String message) {
        this.success = success;
        this.reservationID = reservationID;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getReservationID() {
        return reservationID;
    }

    public String getMessage() {
        return message;
    }
}
