package com.example.L14_minor_project_01.DTO;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderDetailDTO {

    private Long orderId;
    private List<OrderItemDTO> orderItems;
    private Double orderTotalPrice;

}
