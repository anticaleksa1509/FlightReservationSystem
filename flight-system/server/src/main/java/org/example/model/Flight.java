package org.example.model;

import org.example.Main;

import java.time.LocalDate;
import java.util.concurrent.locks.ReentrantLock;

public class Flight {

    private final String flightId;
    private final String from;
    private final String to;
    private final LocalDate date;
    private final int totalSeats;
    private int availableSeats; // volatile?
    private final double basePrice;
    private final double maxPrice;
    private double currentPrice;

    private double zaradaZaKompaniju = 0.0;

    private final ReentrantLock lock = new ReentrantLock();

    public synchronized void dodajZaradu(double vrednost){
        zaradaZaKompaniju += vrednost;
    }

    public double getZaradaZaKompaniju() {
        return zaradaZaKompaniju;
    }

    public Flight(String flightId, String from, String to, LocalDate date,
                  int totalSeats, double basePrice, double maxPrice) {
        this.flightId = flightId;
        this.from = from;
        this.to = to;
        this.date = date;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.basePrice = basePrice;
        this.maxPrice = maxPrice;
        this.currentPrice = basePrice;
    }

    public boolean reserveSeats(int numOfPassengers){

        try {
            lock.lock();
            if(availableSeats >= numOfPassengers){
                updatePrice();
                availableSeats -= numOfPassengers;
                return true;
            }
            return false;
        }finally {
            lock.unlock();
        }

    }

    public void releaseSeats(int numSeats) {

        try {
            lock.lock();
            availableSeats += numSeats;
        }finally {
            lock.unlock();
        }
    }

    public void updatePrice(){
        int soldSeats = totalSeats - availableSeats;
        int increaseStep = soldSeats / 5;
        double newPrice = basePrice * (1 + 0.1 * increaseStep);
        // ukoliko se prodalo 5 karata cena se povecava za 10 posto
        currentPrice = Math.min(newPrice,maxPrice); // ne dozvoljavam da se predje max cena karte
    }

    public String getFlightId() { return flightId; }
    public String getFrom() { return from; }
    public String getTo() { return to; }
    public LocalDate getDate() { return date; }
    public int getAvailableSeats() { return availableSeats; }
    public double getCurrentPrice() { return currentPrice; }
    public ReentrantLock getLock() { return lock; }




}
