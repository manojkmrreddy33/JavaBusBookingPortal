package project1.booking.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import project1.booking.model.Booking;

@Repository
public class BookingDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ==========================
    // Book Ticket
    // ==========================

    public int bookTicket(int userId, int busId, int seats, double amount) {

        String sql =
                "INSERT INTO bookings(user_id, bus_id, seats_booked, total_amount) VALUES(?,?,?,?)";

        return jdbcTemplate.update(sql, userId, busId, seats, amount);
    }

    // ==========================
    // Update Available Seats
    // ==========================

    public int updateAvailableSeats(int busId, int seats) {

        String sql =
                "UPDATE buses " +
                "SET available_seats = available_seats - ? " +
                "WHERE id = ? AND available_seats >= ?";

        return jdbcTemplate.update(sql, seats, busId, seats);
    }

    // ==========================
    // Get All Bookings
    // ==========================

    public List<Booking> getAllBookings() {

        String sql = "SELECT * FROM bookings ORDER BY id DESC";

        return jdbcTemplate.query(sql, new BookingRowMapper());
    }

    // ==========================
    // Get Booking By ID
    // ==========================

    public Booking getBookingById(int id) {

        String sql = "SELECT * FROM bookings WHERE id=?";

        return jdbcTemplate.queryForObject(
                sql,
                new Object[]{id},
                new BookingRowMapper()
        );
    }

    // ==========================
    // Get Bookings By User ID
    // ==========================

    public List<Booking> getBookingsByUserId(int userId) {

        String sql =
                "SELECT * FROM bookings WHERE user_id=? ORDER BY id DESC";

        return jdbcTemplate.query(
                sql,
                new Object[]{userId},
                new BookingRowMapper()
        );
    }

    // ==========================
    // Delete Booking
    // ==========================

    public int deleteBooking(int id) {

        String sql = "DELETE FROM bookings WHERE id=?";

        return jdbcTemplate.update(sql, id);
    }

    // ==========================
    // Total Bookings
    // ==========================

    public int getTotalBookings() {

        String sql = "SELECT COUNT(*) FROM bookings";

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class);

        return count == null ? 0 : count;
    }

    // ==========================
    // Total Revenue
    // ==========================

    public double getTotalRevenue() {

        String sql = "SELECT SUM(total_amount) FROM bookings";

        Double revenue = jdbcTemplate.queryForObject(sql, Double.class);

        return revenue == null ? 0 : revenue;
    }

    // ==========================
    // Booking Row Mapper
    // ==========================

    private static class BookingRowMapper implements RowMapper<Booking> {

        @Override
        public Booking mapRow(ResultSet rs, int rowNum) throws SQLException {

            Booking booking = new Booking();

            booking.setId(rs.getInt("id"));
            booking.setUserId(rs.getInt("user_id"));
            booking.setBusId(rs.getInt("bus_id"));
            booking.setSeatsBooked(rs.getInt("seats_booked"));
            booking.setTotalAmount(rs.getDouble("total_amount"));

            return booking;
        }
    }
}