package project1.booking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project1.booking.dao.BusDAO;
import project1.booking.model.Bus;

@Service
public class BusService {

    @Autowired
    private BusDAO busDAO;

    // Add Bus
    public boolean addBus(String busNumber,
                          String source,
                          String destination,
                          String departure,
                          String arrival,
                          int totalSeats,
                          int availableSeats,
                          double fare) {

        return busDAO.addBus(
                busNumber,
                source,
                destination,
                departure,
                arrival,
                totalSeats,
                availableSeats,
                fare
        ) > 0;
    }

    // Delete Bus
    public boolean deleteBus(int id) {

        return busDAO.deleteBus(id) > 0;
    }

    // Get All Buses
    public List<Bus> getAllBuses() {

        return busDAO.getAllBuses();
    }

    // Get Bus By ID
    public Bus getBusById(int id) {

        return busDAO.getBusById(id);
    }

    // Update Bus
    public boolean updateBus(Bus bus) {

        return busDAO.updateBus(bus) > 0;
    }

    // Total Buses
    public int getTotalBuses() {

        return busDAO.getTotalBuses();
    }

}