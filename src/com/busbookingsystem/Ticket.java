package com.busbookingsystem;

import java.util.*;

public class Ticket {
    private int id;
    private  Bus bus;
    private  int numberofseats;
    private double fare;
    private int custid;
    private List<Integer> bookedseats=new ArrayList<>();


    public int getId() {
        return id;
    }

    public Bus getBus() {
        return bus;
    }

    public int getNumberofseats() {
        return numberofseats;
    }

    public double getFare() {
        return fare;
    }

    public int getCustid() {
        return custid;
    }

    public List<Integer> getBookedseats() {
        return bookedseats;
    }
    public void addBookedSeat(int seatNumber){

    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", bus=" + bus +
                ", numberofseats=" + numberofseats +
                ", fare=" + fare +
                ", custid=" + custid +
                ", bookedseats=" + bookedseats +
                '}';
    }
}
