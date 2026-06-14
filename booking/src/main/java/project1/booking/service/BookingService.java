package project1.booking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project1.booking.dao.BookingDAO;
import project1.booking.model.Booking;

@Service
public class BookingService {

    @Autowired
    private BookingDAO bookingDAO;

    // ==========================
    // Book Ticket
    // ==========================

    public boolean bookTicket(int userId,
                              int busId,
                              int seats,
                              double amount) {

        // Check and update seats first
        int update = bookingDAO.updateAvailableSeats(busId, seats);

        if (update == 0) {
            return false;
        }

        // Insert booking
        int booking = bookingDAO.bookTicket(
                userId,
                busId,
                seats,
                amount
        );

        return booking > 0;
    }
    public List<Booking> getBookingsByUserId(int userId) {

        return bookingDAO.getBookingsByUserId(userId);

    }

    // ==========================
    // Get All Bookings
    // ==========================

    public List<Booking> getAllBookings() {
        return bookingDAO.getAllBookings();
    }

    // ==========================
    // Get Booking By ID
    // ==========================

    public Booking getBookingById(int id) {
        return bookingDAO.getBookingById(id);
    }

    // ==========================
    // Get Bookings By User ID
    // ==========================

    public List<Booking> getBookingsByUserId(int userId) {
        return bookingDAO.getBookingsByUserId(userId);
    }

    // ==========================
    // Delete Booking
    // ==========================

    public boolean deleteBooking(int id) {
        return bookingDAO.deleteBooking(id) > 0;
    }

    // ==========================
    // Total Bookings
    // ==========================

    public int getTotalBookings() {
        return bookingDAO.getTotalBookings();
    }

    // ==========================
    // Total Revenue
    // ==========================

    public double getTotalRevenue() {
        return bookingDAO.getTotalRevenue();
    }

}