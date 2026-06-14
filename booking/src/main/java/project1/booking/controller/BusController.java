package project1.booking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import project1.booking.model.Bus;
import project1.booking.service.BusService;

@Controller
@RequestMapping("/bus")
public class BusController {

    @Autowired
    private BusService busService;

    // ==========================
    // Show Add Bus Page
    // ==========================
    @GetMapping("/add")
    public String showAddBusPage(Model model) {

        model.addAttribute("totalBuses", busService.getTotalBuses());
        model.addAttribute("busList", busService.getAllBuses());

        return "admin-dashboard";
    }

    // ==========================
    // Add Bus
    // ==========================
    @PostMapping("/add")
    public String addBus(@RequestParam String busNumber,
                         @RequestParam String source,
                         @RequestParam String destination,
                         @RequestParam String departure,
                         @RequestParam String arrival,
                         @RequestParam int totalSeats,
                         @RequestParam int availableSeats,
                         @RequestParam double fare) {

        busService.addBus(
                busNumber,
                source,
                destination,
                departure,
                arrival,
                totalSeats,
                availableSeats,
                fare
        );

        return "redirect:/bus/list";
    }

    // ==========================
    // View All Buses
    // ==========================
    @GetMapping("/list")
    public String listBuses(Model model) {

        model.addAttribute("busList", busService.getAllBuses());

        return "bus-list";
    }

    // ==========================
    // View Bus By ID
    // ==========================
    @GetMapping("/{id}")
    public String getBus(@PathVariable int id,
                         Model model) {

        Bus bus = busService.getBusById(id);

        model.addAttribute("bus", bus);

        return "bus-details";
    }

    // ==========================
    // Delete Bus
    // ==========================
    @GetMapping("/delete/{id}")
    public String deleteBus(@PathVariable int id) {

        busService.deleteBus(id);

        return "redirect:/bus/list";
    }

    // ==========================
    // Search Bus
    // ==========================
    @GetMapping("/search")
    public String searchBus(@RequestParam int id,
                            Model model) {

        Bus bus = busService.getBusById(id);

        model.addAttribute("bus", bus);

        return "bus-details";
    }

}