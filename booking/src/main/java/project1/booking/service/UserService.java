package project1.booking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project1.booking.dao.UserDAO;
import project1.booking.model.User;

@Service
public class UserService {

    @Autowired
    private UserDAO userDAO;

    public boolean register(String name, String email,
                            String password, String phone) {

        return userDAO.register(name, email, password, phone) > 0;
    }

    public boolean login(String email, String password) {

        return userDAO.login(email, password) > 0;
    }

    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    public User getUserById(int id) {
        return userDAO.getUserById(id);
    }

    public boolean deleteUser(int id) {
        return userDAO.deleteUser(id) > 0;
    }

    public int getTotalUsers() {
        return userDAO.getTotalUsers();
    }

	public Object getAllUsers1() {
		// TODO Auto-generated method stub
		return null;
	}
	public User getUserByEmailAndPassword(String email, String password) {
	    return userDAO.getUserByEmailAndPassword(email, password);
	}
}