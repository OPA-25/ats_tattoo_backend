package com.tattoo.ats.controller;

import com.tattoo.ats.model.Appointment;
import com.tattoo.ats.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*") // React frontend
public class AppointmentController {

    @Autowired
    private AppointmentRepository repository;

    // Book new appointment
    @PostMapping("/book")
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        return repository.save(appointment);
    }

    // Get all appointments (Admin dashboard)
    @GetMapping("/all")
    public List<Appointment> getAllAppointments() {
        return repository.findAll();
    }

    // Delete appointment
    @DeleteMapping("/delete/{id}")
    public void deleteAppointment(@PathVariable int id) {
        repository.deleteById(id);
    }
}
