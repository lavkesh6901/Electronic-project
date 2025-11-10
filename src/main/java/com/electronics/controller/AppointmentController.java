package com.electronics.controller;

import com.electronics.entity.Appointment;
import com.electronics.entity.User;
import com.electronics.service.AppointmentService;
import com.electronics.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private UserService userService;

    @GetMapping("/book")
    public String bookAppointmentForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("pageTitle", "Book Appointment - ElectroRepair");
        return "appointments/book";
    }

    @PostMapping("/book")
    public String bookAppointment(@ModelAttribute Appointment appointment,
                                  Authentication authentication,
                                  RedirectAttributes redirectAttributes) {
        try {
            String email = authentication.getName();
            User user = userService.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            appointment.setUser(user);
            appointment.setCreatedAt(LocalDateTime.now());
            appointmentService.createAppointment(appointment);

            redirectAttributes.addFlashAttribute("success", "Appointment booked successfully!");
            return "redirect:/appointments/my";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to book appointment: " + e.getMessage());
            return "redirect:/appointments/book";
        }
    }

    @GetMapping("/my")
    public String myAppointments(Model model, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        model.addAttribute("appointments", appointmentService.getUserAppointments(user.getId()));
        model.addAttribute("pageTitle", "My Appointments - ElectroRepair");
        return "appointments/my";
    }
}