package com.optiagenda.dto.response;

import com.optiagenda.entity.Role;
import lombok.Builder;
import lombok.Data;

@Data @Builder
public class AuthResponse {
    private String token;
    private String name;
    private String email;
    private Role role;
}
