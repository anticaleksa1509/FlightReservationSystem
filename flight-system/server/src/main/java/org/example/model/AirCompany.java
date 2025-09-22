package org.example.model;

public class AirCompany {

    private String companyName;
    private double zarada = 0.0;

    public AirCompany(String companyName){
        this.companyName = companyName;
    }

    public synchronized void dodajZaradu(double value){
        zarada += value;
    }

    public double getZarada() {
        return zarada;
    }
}
