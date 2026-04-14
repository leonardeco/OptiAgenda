package com.optiagenda.dto.request;

import com.optiagenda.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @Email(message = "Email invalido")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "La contrasena es obligatoria")
    private String password;

    @NotBlank(message = "El telefono es obligatorio")
    private String phone;

    @NotNull(message = "El rol es obligatorio")
    private Role role;
}
