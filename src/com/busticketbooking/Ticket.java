package com.busticketbooking;

import java.util.List;

public class Ticket {
    private int ticketId;
    private int customerId;
    private Bus bus;
    private int numberOfTickets;
    private double fare;
    private List<Integer> bookedSeats;

    public Ticket(int ticketId, int customerId, Bus bus, int numberOfTickets, double fare, List<Integer> bookedSeats) {
        this.ticketId = ticketId;
        this.customerId = customerId;
        this.bus = bus;
        this.numberOfTickets = numberOfTickets;
        this.fare = fare;
        this.bookedSeats = bookedSeats;
    }

    public Ticket(int ticketId, Bus selectedBus, int numberOfTickets, double totalFare, int customerId) {
    }


    public void addBookedSeat(int seatNumber) {
        bookedSeats.add(seatNumber);
    }

    public int getTicketId() {
        return ticketId;
    }

    public List<Integer> getBookedSeats() {
        return bookedSeats;
    }

    public Bus getBus() {
        return bus;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public double getFare() {
        return fare;
    }

    public int getCustomerId() {
        return customerId;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId=" + ticketId +
                ", customerId=" + customerId +
                ", bus=" + bus +
                ", numberOfTickets=" + numberOfTickets +
                ", fare=" + fare +
                ", bookedSeats=" + bookedSeats +
                '}';
    }
}
