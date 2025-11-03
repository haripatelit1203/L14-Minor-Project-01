package com.example.L14_minor_project_01.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddToOrderDTO {
    private Long productId;
    private Integer quantity;
    private Long userId;
}
