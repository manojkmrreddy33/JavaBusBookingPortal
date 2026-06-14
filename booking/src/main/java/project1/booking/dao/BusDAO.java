package project1.booking.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import project1.booking.model.Bus;

@Repository
public class BusDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ==========================
    // Common Row Mapper
    // ==========================

    private final RowMapper<Bus> busRowMapper = (rs, rowNum) -> {

        Bus bus = new Bus();

        bus.setId(rs.getInt("id"));
        bus.setBusNumber(rs.getString("bus_number"));
        bus.setSource(rs.getString("source"));
        bus.setDestination(rs.getString("destination"));
        bus.setDepartureTime(rs.getString("departure_time"));
        bus.setArrivalTime(rs.getString("arrival_time"));
        bus.setTotalSeats(rs.getInt("total_seats"));
        bus.setAvailableSeats(rs.getInt("available_seats"));
        bus.setFare(rs.getDouble("fare"));

        return bus;
    };

    // ==========================
    // Add Bus Using Bus Object
    // ==========================

    public int addBus(Bus bus) {

        String sql = """
                INSERT INTO buses
                (bus_number, source, destination, departure_time,
                 arrival_time, total_seats, available_seats, fare)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        return jdbcTemplate.update(
                sql,
                bus.getBusNumber(),
                bus.getSource(),
                bus.getDestination(),
                bus.getDepartureTime(),
                bus.getArrivalTime(),
                bus.getTotalSeats(),
                bus.getAvailableSeats(),
                bus.getFare()
        );
    }

    // ==========================
    // Add Bus Using Parameters
    // ==========================

    public int addBus(String busNumber,
                      String source,
                      String destination,
                      String departure,
                      String arrival,
                      int totalSeats,
                      int availableSeats,
                      double fare) {

        String sql = """
                INSERT INTO buses
                (bus_number, source, destination, departure_time,
                 arrival_time, total_seats, available_seats, fare)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        return jdbcTemplate.update(
                sql,
                busNumber,
                source,
                destination,
                departure,
                arrival,
                totalSeats,
                availableSeats,
                fare
        );
    }

    // ==========================
    // Get All Buses
    // ==========================

    public List<Bus> getAllBuses() {

        String sql = "SELECT * FROM buses ORDER BY id";

        return jdbcTemplate.query(sql, busRowMapper);
    }

    // ==========================
    // Get Bus By ID
    // ==========================

    public Bus getBusById(int id) {

        String sql = "SELECT * FROM buses WHERE id=?";

        return jdbcTemplate.queryForObject(
                sql,
                busRowMapper,
                id
        );
    }

    // ==========================
    // Update Bus
    // ==========================

    public int updateBus(Bus bus) {

        String sql = """
                UPDATE buses
                SET bus_number=?,
                    source=?,
                    destination=?,
                    departure_time=?,
                    arrival_time=?,
                    total_seats=?,
                    available_seats=?,
                    fare=?
                WHERE id=?
                """;

        return jdbcTemplate.update(
                sql,
                bus.getBusNumber(),
                bus.getSource(),
                bus.getDestination(),
                bus.getDepartureTime(),
                bus.getArrivalTime(),
                bus.getTotalSeats(),
                bus.getAvailableSeats(),
                bus.getFare(),
                bus.getId()
        );
    }

    // ==========================
    // Delete Bus
    // ==========================

    public int deleteBus(int id) {

        String sql = "DELETE FROM buses WHERE id=?";

        return jdbcTemplate.update(sql, id);
    }

    // ==========================
    // Count Total Buses
    // ==========================

    public int getTotalBuses() {

        String sql = "SELECT COUNT(*) FROM buses";

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class
        );

        return count == null ? 0 : count;
    }

    // ==========================
    // Check Bus Exists
    // ==========================

    public boolean busExists(int id) {

        String sql = "SELECT COUNT(*) FROM buses WHERE id=?";

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                id
        );

        return count != null && count > 0;
    }

}