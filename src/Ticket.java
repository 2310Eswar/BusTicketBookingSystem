package com.busticketbooking;

import java.util.ArrayList;
import java.util.List;

// Ticket class links a Customer to a Bus booking.
// It stores which seats were booked, total fare paid, and the ticket ID.

public class Ticket {

    // --- FIELDS ---
    private int ticketId;
    private int customerId;
    private com.busticketbooking.Bus bus;
    private int numberOfTickets;
    private double fare;
    private List<Integer> bookedSeats;   // stores 0-based seat indices

    // --- CONSTRUCTOR ---
    public Ticket(int ticketId, com.busticketbooking.Bus bus, int numberOfTickets, double fare, int customerId) {
        this.ticketId = ticketId;
        this.bus = bus;
        this.numberOfTickets = numberOfTickets;
        this.fare = fare;
        this.customerId = customerId;
        this.bookedSeats = new ArrayList<>();
    }

    // --- METHOD: Add a booked seat (0-based index) ---
    public void addBookedSeat(int seatNumber) {
        bookedSeats.add(seatNumber);
    }

    // --- GETTER METHODS ---
    public int getTicketId()              { return ticketId; }
    public int getCustomerId()            { return customerId; }
    public com.busticketbooking.Bus getBus()                   { return bus; }
    public int getNumberOfTickets()       { return numberOfTickets; }
    public double getFare()               { return fare; }
    public List<Integer> getBookedSeats() { return bookedSeats; }

    @Override
    public String toString() {
        // Convert 0-based seat indices to 1-based for display
        List<Integer> displaySeats = new ArrayList<>();
        for (int seat : bookedSeats) {
            displaySeats.add(seat + 1);
        }
        return "\n--- Ticket Details ---"
                + "\nTicket ID       : " + ticketId
                + "\nBus ID          : " + bus.getBusId()
                + "\nBus Type        : " + bus.getBusType() + " " + bus.getSeatType()
                + "\nSeats Booked    : " + displaySeats
                + "\nNumber of Seats : " + numberOfTickets
                + "\nTotal Fare      : Rs." + fare;
    }
}
