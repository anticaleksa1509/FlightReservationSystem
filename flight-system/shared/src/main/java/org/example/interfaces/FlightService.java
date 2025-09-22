package org.example.interfaces;

import org.example.reservation.PaymentRequest;
import org.example.reservation.PaymentResponse;
import org.example.reservation.ReservationRequest;
import org.example.reservation.ReservationResponse;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface FlightService extends Remote{

    ReservationResponse reserveFlight(ReservationRequest reservationRequest) throws RemoteException;
    PaymentResponse payTickets(PaymentRequest paymentRequest) throws RemoteException;


}
