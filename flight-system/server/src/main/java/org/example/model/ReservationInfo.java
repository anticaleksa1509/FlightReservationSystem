package org.example.model;

import java.time.Instant;

public class ReservationInfo {

    private final String reservationId;
    private final String flightId;
    private final int numSeats;
    private final Instant timestamp;
    private volatile boolean paid;
    private final double reservedPrice;



    public ReservationInfo(String reservationId, String flightId, int numSeats,double reservedPrice) {
        this.reservationId = reservationId;
        this.flightId = flightId;
        this.numSeats = numSeats;
        this.timestamp = Instant.now();//trenutak kada smo napravili rezervaciju
        this.paid = false;
        this.reservedPrice = reservedPrice;
    }

    public double getReservedPrice() {
        return reservedPrice;
    }

    public String getReservationId() { return reservationId; }
    public String getFlightId() { return flightId; }
    public int getNumSeats() { return numSeats; }
    public Instant getTimestamp() { return timestamp; }
    public boolean isPaid() { return paid; }

    public void markAsPaid() {
        this.paid = true;
    }


}
