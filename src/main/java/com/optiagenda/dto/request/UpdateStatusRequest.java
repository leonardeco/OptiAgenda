package com.optiagenda.dto.request;

import com.optiagenda.entity.AppointmentStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateStatusRequest {
    @NotNull(message = "El estado es obligatorio")
    private AppointmentStatus status;
}
