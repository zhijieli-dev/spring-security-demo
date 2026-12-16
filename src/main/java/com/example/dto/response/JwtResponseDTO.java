package com.example.dto.response;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class JwtResponseDTO {
    private String accessToken;
    private String tokenType;
}
