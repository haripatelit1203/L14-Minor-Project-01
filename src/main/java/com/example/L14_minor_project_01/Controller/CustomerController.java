package com.example.L14_minor_project_01.Controller;

import com.example.L14_minor_project_01.DTO.AddToOrderDTO;
import com.example.L14_minor_project_01.DTO.OrderDetailDTO;
import com.example.L14_minor_project_01.DTO.ProductDTO;
import com.example.L14_minor_project_01.DTO.ResponseDTO;
import com.example.L14_minor_project_01.Exception.NotFoundException;
import com.example.L14_minor_project_01.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getProductsByKeyword(@RequestParam String keyword, @RequestParam Integer pageSize, @RequestParam Integer pageNo){
        Pageable pageable = Pageable.ofSize(pageSize)
                .withPage(pageNo);
        return ResponseEntity.ok(customerService.getProductByKeyword(keyword,pageable));
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<ProductDTO> getProduct(@PathVariable Long id){
        return ResponseEntity.ok(customerService.getProduct(id));
    }

    @PostMapping("/order-item")
    public ResponseEntity<OrderDetailDTO> addToOrder(@RequestBody AddToOrderDTO addToOrderDTO) throws NotFoundException {
        OrderDetailDTO response = customerService.addToOrder(addToOrderDTO);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/order/{id}/submit")
    public ResponseEntity<ResponseDTO> submitOrder(@PathVariable Long id){
        return ResponseEntity.ok(customerService.submitOrder(id));
    }

//    @GetMapping("/orders")
//    public ResponseEntity<List<OrderDetailDTO>> getAllOrders(){
//
//    }
}
