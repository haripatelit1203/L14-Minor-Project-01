package com.example.L14_minor_project_01.DTO;

import com.example.L14_minor_project_01.Entity.OrderItem;
import lombok.*;


@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDTO {
    private Long id;
    private Integer quantity;
    private Double price;
    private String productName;
    private Double totalPrice;

    public static OrderItemDTO mapOrderItemToDTO(OrderItem orderItem){
        OrderItemDTO orderItemDTO = OrderItemDTO.builder()
                .id(orderItem.getId())
                .price(orderItem.getPrice())
                .quantity(orderItem.getQuantity())
                .totalPrice(orderItem.getPrice()*orderItem.getQuantity())
                .productName(orderItem.getProduct().getName())
                .build();
        return orderItemDTO;
    }
}
