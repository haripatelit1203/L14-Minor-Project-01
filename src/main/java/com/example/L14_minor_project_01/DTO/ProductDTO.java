package com.example.L14_minor_project_01.DTO;

import com.example.L14_minor_project_01.Entity.Product;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {

    private Long id;
    private String name;
    private String description;

    private Double price;
    private Integer stock;
    private Boolean active;

    private String imageUrl;

    private Long companyId;
    private Long categoryId;

    public static ProductDTO buildDTOFromProduct(Product product){
        ProductDTO productDTO = ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .stock(product.getStock())
                .active(product.getActive())
                .categoryId(product.getCategory().getId())
                .companyId(product.getCompany().getId())
                .description(product.getDescription())
                .imageUrl(product.getImageUrl())
                .build();
        return productDTO;
    }
}
