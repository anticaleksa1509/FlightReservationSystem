package org.example.model;

import org.example.reservation.PaymentRequest;
import org.example.reservation.PaymentResponse;
import org.example.reservation.ReservationRequest;
import org.example.reservation.ReservationResponse;

import java.lang.reflect.MalformedParameterizedTypeException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class FlightData {

    private final Map<String,Flight> flights = new ConcurrentHashMap<>();
    private final Map<String,ReservationInfo> reservations = new ConcurrentHashMap<>();
    private final Map<String,AirCompany> kompanije = new ConcurrentHashMap<>();
    private final ReentrantLock lock = new ReentrantLock();

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);


    public FlightData(){
        initFlights();
    }

    private void initFlights(){

        LocalDate today = LocalDate.now();
        flights.put("WIZ202", new Flight("WIZ202", "BEG", "LON", today, 100, 100.0, 300.0));
        flights.put("LH123", new Flight("LH123", "BEG", "PERTH", today, 50, 200.0, 500.0));
        kompanije.put("WIZ202", new AirCompany("WIZ202"));
        kompanije.put("LH123", new AirCompany("LH123"));

    }

    public ReservationResponse reserveFlight(ReservationRequest request){

        Optional<Flight> flightOptional = flights.values().stream().filter(flight ->
                flight.getFrom().equalsIgnoreCase(request.getFrom()) &&
                flight.getTo().equalsIgnoreCase(request.getTo())  &&
                flight.getDate().equals(request.getDate())).findFirst();

        if(flightOptional.isEmpty()){
            return new ReservationResponse(false,null,"Let nije pronadjen");
        }
        
        Flight flight = flightOptional.get();

        try {
            flight.getLock().lock();

            if (flight.reserveSeats(request.getNumOfPassengers())) {

                String reservationID = UUID.randomUUID().toString();
                ReservationInfo reservation = new ReservationInfo(reservationID, flight.getFlightId(), request.getNumOfPassengers(),
                        flight.getCurrentPrice());

                reservations.put(reservationID, reservation);


                scheduler.schedule(() -> cancelIfNotPaid(reservationID), 10, TimeUnit.SECONDS);

                return new ReservationResponse(true, reservationID, "Rezervacija uspesna");

            } else {
                return new ReservationResponse(false, null,"Nema dovoljno mesta");
            }
        }finally {
            flight.getLock().unlock();
        }

    }

    public PaymentResponse payReservation(PaymentRequest request){
        ReservationInfo reservation = reservations.get(request.getReservationId());
        if(reservation == null){
            return new PaymentResponse(false,"Rezervacija ne postoji ili je istekla");
        }
        if(reservation.isPaid()){
            return new PaymentResponse(false,"Vec je placena rezervacija");
        }
        Flight flight = flights.get(reservation.getFlightId());

        flight.getLock().lock();
        try {
            reservation.markAsPaid();
            AirCompany airCompany = kompanije.get(reservation.getFlightId());
            airCompany.dodajZaradu(reservation.getReservedPrice());
            flight.dodajZaradu(reservation.getReservedPrice());

            return new PaymentResponse(true,"Rezervacija je uspesno placena po ceni od " + String.format("%.2f",reservation.getReservedPrice()) + " " +
                    "a trenutna zarada je " + airCompany.getZarada());

        }finally {
            flight.getLock().unlock();
        }

    }

    private void cancelIfNotPaid(String reservationID){

        ReservationInfo reservation = reservations.get(reservationID);

        if(reservation != null && !reservation.isPaid()){

            Flight flight = flights.get(reservation.getFlightId());
            flight.getLock().lock();

            try {
                //da li je trebalo da bude lock?
                flight.releaseSeats(reservation.getNumSeats());
                reservations.remove(reservationID);

            }finally {
                flight.getLock().unlock();
            }
        }
    }


}
