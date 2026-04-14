package com.optiagenda.dto.response;

import com.optiagenda.entity.AppointmentStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data @Builder
public class AppointmentResponse {
    private Long id;
    private String clientName;
    private String clientEmail;
    private String professionalName;
    private String professionalEmail;
    private LocalDateTime dateTime;
    private String notes;
    private AppointmentStatus status;
    private LocalDateTime createdAt;
}
