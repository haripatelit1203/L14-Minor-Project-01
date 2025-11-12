package com.example.L14_minor_project_01.Controller;

import com.example.L14_minor_project_01.DTO.PasswordReqDto;
import com.example.L14_minor_project_01.DTO.ProductDTO;
import com.example.L14_minor_project_01.DTO.SignUpResponse;
import com.example.L14_minor_project_01.DTO.UserDto;
import com.example.L14_minor_project_01.Exception.NotFoundException;
import com.example.L14_minor_project_01.Service.CustomerService;
import com.example.L14_minor_project_01.Service.PublicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private PublicService publicService;


    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getProductsByKeyword(@RequestParam String keyword, @RequestParam Integer pageSize, @RequestParam Integer pageNo){
        Pageable pageable = Pageable.ofSize(pageSize)
                .withPage(pageNo);
        return ResponseEntity.ok(customerService.getProductByKeyword(keyword,pageable));
    }

    @PostMapping("/signup")
    ResponseEntity<SignUpResponse> createCustomerUser(@RequestBody UserDto userDto){
        SignUpResponse response = publicService.createUser(userDto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/password-reset/{token}")
    ResponseEntity<String> resetPassword(@RequestBody PasswordReqDto passwordReqDto, @PathVariable String token) throws NotFoundException {
        String response = publicService.resetPassword(passwordReqDto,token);
        return ResponseEntity.ok(response);
    }
}
