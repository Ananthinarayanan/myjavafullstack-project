package first.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import first.project.model.Bookingmodel;
import first.project.repository.Bookingrepository;

@RestController
@RequestMapping("/api/booking")
@CrossOrigin(origins = "http://localhost:3000")
public class Bookingcontroller {

    @Autowired
    private Bookingrepository bookingRepository;

    @PostMapping("/save")
    public Bookingmodel saveBooking(@RequestBody Bookingmodel booking) {
        return bookingRepository.save(booking);
    }
}