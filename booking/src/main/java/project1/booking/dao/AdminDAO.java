package project1.booking.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AdminDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Admin Login
    public int login(String username, String password) {

        String sql = "SELECT COUNT(*) FROM admin WHERE username=? AND password=?";

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                username,
                password
        );

        return count == null ? 0 : count;
    }

    // Count Total Admins
    public int getTotalAdmins() {

        String sql = "SELECT COUNT(*) FROM admin";

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class
        );

        return count == null ? 0 : count;
    }
}