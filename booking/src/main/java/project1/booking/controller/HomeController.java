package project1.booking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // ==========================
    // Home Page
    // ==========================

    @GetMapping("/")
    public String home() {
        return "index";
    }

    // ==========================
    // Index Page
    // ==========================

    @GetMapping("/index")
    public String index() {
        return "index";
    }

    // ==========================
    // User Login
    // ==========================

    @GetMapping("/login")
    public String login() {
        return "redirect:/user/login";
    }

    // ==========================
    // Admin Login
    // ==========================

    @GetMapping("/admin")
    public String admin() {
        return "redirect:/admin/login";
    }

    // ==========================
    // Register
    // ==========================

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    // ==========================
    // Book Ticket
    // ==========================

    @GetMapping("/book")
    public String bookTicket() {
        return "book-ticket";
    }

}