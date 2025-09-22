package org.example.reservation;

import java.io.Serializable;
import java.time.LocalDate;

public class ReservationRequest implements Serializable {

    private final String to;
    private final String from;
    private final int numOfPassengers;
    private final boolean roundTrip;
    private final LocalDate date;

    public ReservationRequest(String from, String to, int numOfPassengers, boolean roundTrip, LocalDate date) {
        this.to = to;
        this.from = from;
        this.numOfPassengers = numOfPassengers;
        this.roundTrip = roundTrip;
        this.date = date;
    }

    public String getTo() {
        return to;
    }

    public String getFrom() {
        return from;
    }

    public int getNumOfPassengers() {
        return numOfPassengers;
    }

    public boolean isRoundTrip() {
        return roundTrip;
    }

    public LocalDate getDate() {
        return date;
    }
}
