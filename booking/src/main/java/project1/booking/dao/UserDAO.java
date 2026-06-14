package project1.booking.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import project1.booking.model.User;

@Repository
public class UserDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ==========================
    // Register User
    // ==========================

    public int register(String name,
                        String email,
                        String password,
                        String phone) {

        String sql =
                "INSERT INTO users(name,email,password,phone) VALUES(?,?,?,?)";

        return jdbcTemplate.update(
                sql,
                name,
                email,
                password,
                phone
        );
    }

    // ==========================
    // User Login
    // ==========================

    public int login(String email,
                     String password) {

        String sql =
                "SELECT COUNT(*) FROM users WHERE email=? AND password=?";

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                email,
                password
        );

        return count == null ? 0 : count;
    }

    // ==========================
    // Get All Users
    // ==========================

    public List<User> getAllUsers() {

        String sql = "SELECT * FROM users ORDER BY id";

        return jdbcTemplate.query(sql, new RowMapper<User>() {

            @Override
            public User mapRow(ResultSet rs, int rowNum)
                    throws SQLException {

                User user = new User();

                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));

                return user;
            }

        });
    }

    // ==========================
    // Get User By ID
    // ==========================

    public User getUserById(int id) {

        String sql = "SELECT * FROM users WHERE id=?";

        return jdbcTemplate.queryForObject(
                sql,
                new Object[]{id},
                new RowMapper<User>() {

                    @Override
                    public User mapRow(ResultSet rs,
                                       int rowNum)
                            throws SQLException {

                        User user = new User();

                        user.setId(rs.getInt("id"));
                        user.setName(rs.getString("name"));
                        user.setEmail(rs.getString("email"));
                        user.setPassword(rs.getString("password"));
                        user.setPhone(rs.getString("phone"));

                        return user;
                    }

                });
    }

    // ==========================
    // Delete User
    // ==========================

    public int deleteUser(int id) {

        String sql = "DELETE FROM users WHERE id=?";

        return jdbcTemplate.update(sql, id);
    }

    // ==========================
    // Count Total Users
    // ==========================

    public int getTotalUsers() {

        String sql = "SELECT COUNT(*) FROM users";

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class
        );

        return count == null ? 0 : count;
    }
    public User getUserByEmailAndPassword(String email, String password) {

        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        List<User> users = jdbcTemplate.query(
                sql,
                new Object[]{email, password},
                (rs, rowNum) -> {

                    User user = new User();

                    user.setId(rs.getInt("id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));
                    user.setPassword(rs.getString("password"));
                    user.setPhone(rs.getString("phone"));

                    return user;
                });

        return users.isEmpty() ? null : users.get(0);
    }

}