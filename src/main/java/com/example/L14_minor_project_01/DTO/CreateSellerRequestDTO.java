package com.example.L14_minor_project_01.DTO;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSellerRequestDTO {
    private String name;
    private String email;
    private Long companyId;
}
