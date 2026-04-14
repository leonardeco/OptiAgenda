package com.optiagenda.service;

import com.optiagenda.dto.request.AppointmentRequest;
import com.optiagenda.dto.request.UpdateStatusRequest;
import com.optiagenda.dto.response.AppointmentResponse;
import com.optiagenda.entity.Appointment;
import com.optiagenda.entity.Role;
import com.optiagenda.entity.User;
import com.optiagenda.repository.AppointmentRepository;
import com.optiagenda.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;

    public AppointmentResponse create(AppointmentRequest request, User client) {
        User professional = userRepository.findById(request.getProfessionalId())
                .filter(u -> u.getRole() == Role.PROFESSIONAL)
                .orElseThrow(() -> new EntityNotFoundException("Profesional no encontrado"));

        if (appointmentRepository.existsByProfessionalAndDateTime(professional, request.getDateTime())) {
            throw new IllegalArgumentException("El profesional ya tiene una cita en ese horario");
        }

        Appointment appointment = Appointment.builder()
                .client(client)
                .professional(professional)
                .dateTime(request.getDateTime())
                .notes(request.getNotes())
                .build();

        return toResponse(appointmentRepository.save(appointment));
    }

    public List<AppointmentResponse> getMyAppointments(User user) {
        List<Appointment> appointments = user.getRole() == Role.CLIENT
                ? appointmentRepository.findByClient(user)
                : appointmentRepository.findByProfessional(user);
        return appointments.stream().map(this::toResponse).toList();
    }

    public List<AppointmentResponse> getAll() {
        return appointmentRepository.findAll().stream().map(this::toResponse).toList();
    }

    public AppointmentResponse updateStatus(Long id, UpdateStatusRequest request, User user) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cita no encontrada"));

        boolean isOwner = appointment.getClient().getId().equals(user.getId())
                || appointment.getProfessional().getId().equals(user.getId());

        if (!isOwner && user.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("No tienes permiso para modificar esta cita");
        }

        appointment.setStatus(request.getStatus());
        return toResponse(appointmentRepository.save(appointment));
    }

    public void delete(Long id, User user) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cita no encontrada"));

        if (!appointment.getClient().getId().equals(user.getId()) && user.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("No tienes permiso para eliminar esta cita");
        }

        appointmentRepository.delete(appointment);
    }

    private AppointmentResponse toResponse(Appointment a) {
        return AppointmentResponse.builder()
                .id(a.getId())
                .clientName(a.getClient().getName())
                .clientEmail(a.getClient().getEmail())
                .professionalName(a.getProfessional().getName())
                .professionalEmail(a.getProfessional().getEmail())
                .dateTime(a.getDateTime())
                .notes(a.getNotes())
                .status(a.getStatus())
                .createdAt(a.getCreatedAt())
                .build();
    }
}
