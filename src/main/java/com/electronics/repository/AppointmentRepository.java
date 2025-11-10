package com.electronics.repository;

import com.electronics.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByUserId(Long userId);
    List<Appointment> findByStatus(String status);
    List<Appointment> findByUserIdOrderByAppointmentDateDesc(Long userId);
}