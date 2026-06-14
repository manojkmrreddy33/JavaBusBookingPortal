
package project1.booking.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import project1.booking.model.Booking;
import project1.booking.service.BookingService;
import project1.booking.service.BusService;

@Controller
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private BusService busService;

    // ==========================
    // Book Ticket Page
    // ==========================

    @GetMapping("/book")
    public String bookPage(Model model) {

        model.addAttribute("busList", busService.getAllBuses());

        return "book-ticket";
    }

    // ==========================
    // Book Ticket
    // ==========================

    @PostMapping("/book")
    public String bookTicket(HttpSession session,
                             @RequestParam int busId,
                             @RequestParam int seats,
                             @RequestParam double amount,
                             Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/user/login";
        }

        boolean booked = bookingService.bookTicket(
                userId,
                busId,
                seats,
                amount
        );

        if (booked) {

            model.addAttribute("bookingId", "BK" + System.currentTimeMillis());
            model.addAttribute("userId", userId);
            model.addAttribute("busId", busId);
            model.addAttribute("seats", seats);
            model.addAttribute("amount", amount);
            model.addAttribute("bookingDate", LocalDate.now());

            return "booking-success";
        }

        model.addAttribute("error", "Booking Failed");
        model.addAttribute("busList", busService.getAllBuses());

        return "book-ticket";
    }

    // ==========================
    // User - My Bookings
    // ==========================

    @GetMapping("/my-bookings")
    public String myBookings(HttpSession session, Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/user/login";
        }

        List<Booking> bookings = bookingService.getBookingsByUserId(userId);

        if (bookings == null || bookings.isEmpty()) {
            return "no-booking";
        }

        model.addAttribute("bookingList", bookings);
        model.addAttribute("isUser", true);

        return "booking-list";
    }

    // ==========================
    // Admin - All Bookings
    // ==========================

    @GetMapping("/list")
    public String bookingList(Model model) {

        model.addAttribute(
                "bookingList",
                bookingService.getAllBookings()
        );

        model.addAttribute("isAdmin", true);

        return "booking-list";
    }

    // ==========================
    // View Booking Details
    // ==========================

    @GetMapping("/view/{id}")
    public String getBooking(@PathVariable int id,
                             Model model) {

        Booking booking = bookingService.getBookingById(id);

        if (booking == null) {

            model.addAttribute("error", "Booking Not Found");

            return "booking-list";
        }

        model.addAttribute("booking", booking);

        return "booking-details";
    }

    // ==========================
    // Cancel Booking (Admin)
    // ==========================

    @GetMapping("/delete/{id}")
    public String deleteBooking(@PathVariable int id) {

        bookingService.deleteBooking(id);

        return "redirect:/booking/list";
    }

    // ==========================
    // Booking Success
    // ==========================

    @GetMapping("/success")
    public String success() {

        return "booking-success";
    }
}

