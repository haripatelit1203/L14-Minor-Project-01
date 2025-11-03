package com.example.L14_minor_project_01.Controller;

import com.example.L14_minor_project_01.DTO.CreateResponseDTO;
import com.example.L14_minor_project_01.DTO.ProductDTO;
import com.example.L14_minor_project_01.DTO.ResponseDTO;
import com.example.L14_minor_project_01.Exception.NotFoundException;
import com.example.L14_minor_project_01.Service.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seller")
public class SellerController {

    @Autowired
    private SellerService sellerService;
    @PostMapping("/product")
    public ResponseEntity<CreateResponseDTO> createProduct(@RequestBody ProductDTO productDTO){
        return ResponseEntity.ok(sellerService.createProduct(productDTO));
    }

    @GetMapping("/product")
    public ResponseEntity<List<ProductDTO>> getProducts(){
        return ResponseEntity.ok(sellerService.getProducts());
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<ResponseDTO> updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO){
        return ResponseEntity.ok(sellerService.updateProduct(id,productDTO));
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<ResponseDTO> deleteProduct(@PathVariable Long id) throws NotFoundException {
        return ResponseEntity.ok(sellerService.deleteProduct(id));
    }

//    @PutMapping("/order/{id}/submit")
//    public ResponseEntity<ResponseDTO> submitOrder(@PathVariable Long id){
//        Seller will Accept the Order
//    }
}
