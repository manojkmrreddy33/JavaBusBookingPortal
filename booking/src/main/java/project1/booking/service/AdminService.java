package project1.booking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project1.booking.dao.AdminDAO;

@Service
public class AdminService {

    @Autowired
    private AdminDAO adminDAO;

    // Login
    public boolean login(String username, String password) {
        return adminDAO.login(username, password) > 0;
    }

    // Total Admins
    public int getTotalAdmins() {
        return adminDAO.getTotalAdmins();
    }
}