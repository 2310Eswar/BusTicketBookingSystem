package com.busbookingsystem;

import java.util.List;

public class Ticket {
    private int ticketId;
    private List<Integer> bookedSeats;
    private Bus bus;
    private int numberOfTicket;
    private double fare;
    private int customerId;


    public int getTicketId() {
        return ticketId;
    }

    public List<Integer> getBookedSeats() {
        return bookedSeats;
    }

    public Bus getBus() {
        return bus;
    }

    public int getNumberOfTicket() {
        return numberOfTicket;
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
                ", bookedSeats=" + bookedSeats +
                ", bus=" + bus +
                ", numberOfTicket=" + numberOfTicket +
                ", fare=" + fare +
                ", customerId=" + customerId +
                '}';
    }
    public void addBookedSeat(int seatNumber){
        bookedSeats.add(seatNumber);
    }

    public Ticket(int ticketId,  Bus bus, int numberOfTicket, double fare, int customerId) {
        this.ticketId = ticketId;

        this.bus = bus;
        this.numberOfTicket = numberOfTicket;
        this.fare = fare;
        this.customerId = customerId;
    }
}
