package com.example.bustransporttracker;

public class Bus {
    private String busNumber;
    private String route;
    private int fare;
    private String eta;

    public Bus(String busNumber, String route, int fare, String eta) {
        this.busNumber = busNumber;
        this.route = route;
        this.fare = fare;
        this.eta = eta;
    }

    // Getters
    public String getBusNumber() { return busNumber; }
    public String getRoute() { return route; }
    public int getFare() { return fare; }
    public String getEta() { return eta; }

    // Setters
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }
    public void setRoute(String route) { this.route = route; }
    public void setFare(int fare) { this.fare = fare; }
    public void setEta(String eta) { this.eta = eta; }
}