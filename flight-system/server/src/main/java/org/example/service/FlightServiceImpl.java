package org.example.service;

import org.example.interfaces.FlightService;
import org.example.model.FlightData;
import org.example.reservation.PaymentRequest;
import org.example.reservation.PaymentResponse;
import org.example.reservation.ReservationRequest;
import org.example.reservation.ReservationResponse;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class FlightServiceImpl extends UnicastRemoteObject implements FlightService{

    private final FlightData flightData;

    public FlightServiceImpl(FlightData flightData) throws RemoteException {
        super();
        this.flightData = flightData;
    }
    @Override
    public ReservationResponse reserveFlight(ReservationRequest reservationRequest) throws RemoteException {
        return flightData.reserveFlight(reservationRequest);
    }

    @Override
    public PaymentResponse payTickets(PaymentRequest paymentRequest) throws RemoteException {
        return flightData.payReservation(paymentRequest);
    }
}
