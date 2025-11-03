package com.example.L14_minor_project_01.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateResponseDTO {
    private Long id;
    private String errorCode;
    private String message;
}
