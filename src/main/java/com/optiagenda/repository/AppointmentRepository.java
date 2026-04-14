package com.optiagenda.repository;

import com.optiagenda.entity.Appointment;
import com.optiagenda.entity.AppointmentStatus;
import com.optiagenda.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByClient(User client);
    List<Appointment> findByProfessional(User professional);
    List<Appointment> findByStatus(AppointmentStatus status);
    boolean existsByProfessionalAndDateTime(User professional, LocalDateTime dateTime);
}
