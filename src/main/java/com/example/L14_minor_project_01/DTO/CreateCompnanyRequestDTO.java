package com.example.L14_minor_project_01.DTO;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateCompnanyRequestDTO {
    private Long id;
    private String name;
    private Boolean active;
}
