package org.example.server;

import org.example.interfaces.FlightService;
import org.example.model.FlightData;
import org.example.service.FlightServiceImpl;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class FlightServer {

    public static void main(String[] args) throws RemoteException {

        FlightData flightData = new FlightData();
        FlightService flightService = new FlightServiceImpl(flightData);

        Registry registry = LocateRegistry.createRegistry(1099);
        registry.rebind("FlightService",flightService);

        System.out.println("Server registrovan na 1099 RMI portu");


    }
}
