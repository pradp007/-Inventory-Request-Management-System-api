package com.inventoryrequest.dto;

import com.inventoryrequest.enums.Role;
import lombok.*;

@Data @AllArgsConstructor @Builder
public class AuthResponse {
    private String token;
    private Long id;
    private String name;
    private String email;
    private Role role;
}
