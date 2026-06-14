package project1.booking.model;

import java.sql.Timestamp;

public class Booking {

    private int id;
    private int userId;
    private int busId;
    private int seatsBooked;
    private double totalAmount;
    private Timestamp bookingDate;

    public Booking() {
    }

    // -----------------------
    // ID
    // -----------------------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // -----------------------
    // User ID
    // -----------------------

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    // -----------------------
    // Bus ID
    // -----------------------

    public int getBusId() {
        return busId;
    }

    public void setBusId(int busId) {
        this.busId = busId;
    }

    // -----------------------
    // Seats Booked
    // -----------------------

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(int seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    // -----------------------
    // Total Amount
    // -----------------------

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    // -----------------------
    // Booking Date
    // -----------------------

    public Timestamp getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(Timestamp bookingDate) {
        this.bookingDate = bookingDate;
    }

}