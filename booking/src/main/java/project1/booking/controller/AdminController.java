package project1.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import project1.booking.service.AdminService;
import project1.booking.service.BusService;
import project1.booking.service.BookingService;
import project1.booking.service.UserService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private BusService busService;

    @Autowired
    private UserService userService;

    @Autowired
    private BookingService bookingService;

    @GetMapping("/users")
    public String users(Model model) {

        model.addAttribute("users", userService.getAllUsers());

        return "user-list";
    }
    // =========================
    // Admin Login Page
    // =========================

    @GetMapping("/login")
    public String loginPage() {
        return "admin-login";
    }

    // =========================
    // Admin Login Action
    // =========================

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {

        boolean valid = adminService.login(username, password);

        if (valid) {

        	model.addAttribute("totalBuses", busService.getTotalBuses());
            model.addAttribute("totalUsers", userService.getTotalUsers());
            model.addAttribute("totalBookings", bookingService.getTotalBookings());
            model.addAttribute("totalRevenue", bookingService.getTotalRevenue());

            model.addAttribute("busList", busService.getAllBuses());

            return "admin-dashboard";
        }

        model.addAttribute("error", "Invalid Username or Password");

        return "admin-login";
    }

    // =========================
    // Dashboard
    // =========================

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalBuses", busService.getTotalBuses());
        model.addAttribute("totalUsers", userService.getTotalUsers());
        model.addAttribute("totalBookings", bookingService.getTotalBookings());
        model.addAttribute("totalRevenue", bookingService.getTotalRevenue());

        model.addAttribute("busList", busService.getAllBuses());

        return "admin-dashboard";
    }

    // =========================
    // View Users
    // =========================

    @GetMapping("/bookings")
    public String bookings(Model model) {

        model.addAttribute("bookingList",
                bookingService.getAllBookings());

        return "booking-list";
    }
    // =========================
    // Logout
    // =========================

    @GetMapping("/logout")
    public String logout() {

        return "redirect:/";
    }

}