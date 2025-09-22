package org.example.concurrentClients;

import org.example.interfaces.FlightService;
import org.example.reservation.PaymentRequest;
import org.example.reservation.PaymentResponse;
import org.example.reservation.ReservationRequest;
import org.example.reservation.ReservationResponse;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.time.LocalDate;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Clients {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            FlightService service = (FlightService) registry.lookup("FlightService");
            ExecutorService executors = Executors.newFixedThreadPool(5);
            Random random = new Random();

            for (int i = 1; i <= 10; i++) {
                String clientID = "Klijent " + i;
                boolean cePlatiti = random.nextDouble() >= 0.3;

                executors.submit(() -> {
                    try {
                        ReservationRequest request = new ReservationRequest(
                                "BEG", "LON", 5, false, LocalDate.now()
                        );

                        ReservationResponse response = service.reserveFlight(request);
                        if (response.isSuccess()) {
                            System.out.println(clientID + " uspesna rezervacija " + response.getReservationID());

                            if (cePlatiti) {
                                Thread.sleep(2000);
                                PaymentResponse payRes = service.payTickets(
                                        new PaymentRequest(response.getReservationID()));
                                System.out.println(clientID + " " + payRes.getMessage());

                            } else {
                                System.out.println(clientID + " nece da plati odmah, ceka da istekne rezervacija");
                                Thread.sleep(15000); //cekam da istekne

                                PaymentResponse payRes = service.payTickets(
                                        new PaymentRequest(response.getReservationID()));
                                System.out.println(clientID + " pokusava kasno da plati : " + payRes.getMessage());
                            }

                        } else {
                            System.out.println(clientID + " neuspesna rezervacija: " + response.getMessage());
                        }

                    } catch (Exception e) {
                        System.err.println(clientID + " greska: " + e.getMessage());
                    }
                });
            }

            executors.shutdown();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
