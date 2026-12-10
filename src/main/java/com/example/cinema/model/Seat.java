package com.example.cinema.model;

public class Seat {

    private Long id;
    private Session session;
    private int row;
    private int number;
    private boolean booked;

    public Seat() {}

    public Seat(Long id, Session session, int row, int number, boolean booked) {
        this.id = id;
        this.session = session;
        this.row = row;
        this.number = number;
        this.booked = booked;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Session getSession() { return session; }
    public void setSession(Session session) { this.session = session; }

    public int getRow() { return row; }
    public void setRow(int row) { this.row = row; }

    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }

    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }
}

