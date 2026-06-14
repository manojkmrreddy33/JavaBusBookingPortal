package project1.booking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import project1.booking.model.User;
import project1.booking.service.UserService;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // ===========================
    // User Login Page
    // ===========================

    @GetMapping("/login")
    public String loginPage() {
        return "user-login";
    }

    // ===========================
    // User Login
    // ===========================

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        User user = userService.getUserByEmailAndPassword(email, password);

        if (user != null) {

            session.setAttribute("userId", user.getId());
            session.setAttribute("userName", user.getName());
            session.setAttribute("userEmail", user.getEmail());

            return "redirect:/user/dashboard";
        }

        model.addAttribute("error", "Invalid Email or Password");
        return "user-login";
    }

    // ===========================
    // Registration Page
    // ===========================

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // ===========================
    // Register User
    // ===========================

    @PostMapping("/register")
    public String register(@RequestParam String name,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String phone) {

        userService.register(name, email, password, phone);

        return "redirect:/user/login";
    }

    // ===========================
    // User Dashboard
    // ===========================

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        if (session.getAttribute("userId") == null) {
            return "redirect:/user/login";
        }

        model.addAttribute("userName", session.getAttribute("userName"));

        return "user-dashboard";
    }

    // ===========================
    // View All Users
    // ===========================

    @GetMapping("/list")
    public String userList(Model model) {

        List<User> users = userService.getAllUsers();

        model.addAttribute("users", users);

        return "user-list";
    }

    // ===========================
    // View User By ID
    // ===========================

    @GetMapping("/{id}")
    public String getUser(@PathVariable int id,
                          Model model) {

        User user = userService.getUserById(id);

        model.addAttribute("user", user);

        return "user-details";
    }

    // ===========================
    // Delete User
    // ===========================

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable int id) {

        userService.deleteUser(id);

        return "redirect:/user/list";
    }

    // ===========================
    // Logout
    // ===========================

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }

}