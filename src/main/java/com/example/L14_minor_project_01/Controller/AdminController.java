package com.example.L14_minor_project_01.Controller;

import com.example.L14_minor_project_01.DTO.CreateCompnanyRequestDTO;
import com.example.L14_minor_project_01.DTO.CreateResponseDTO;
import com.example.L14_minor_project_01.DTO.CreateSellerRequestDTO;
import com.example.L14_minor_project_01.DTO.ResponseDTO;
import com.example.L14_minor_project_01.Exception.NotFoundException;
import com.example.L14_minor_project_01.Repo.UserRepo;
import com.example.L14_minor_project_01.Service.AdminService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "ADMIN Panel APIs", description = "APIs for managing Sellers, Company, Category")
@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private static Logger LOGGER = LoggerFactory.getLogger(AdminController.class);

    @Autowired
    private AdminService adminService;



    @PostMapping("/company")
    public ResponseEntity<CreateResponseDTO> createCompany(@RequestBody CreateCompnanyRequestDTO createCompnanyRequestDTO){
        LOGGER.info("Creating Company");
        return ResponseEntity.ok(adminService.createCompany(createCompnanyRequestDTO));
    }


    @PostMapping("/seller")
    public ResponseEntity<CreateResponseDTO> createSeller(@RequestBody @Valid CreateSellerRequestDTO createSellerRequestDTO){
        LOGGER.info("Creating Seller");
        return ResponseEntity.ok(adminService.createSeller(createSellerRequestDTO));
    }

    @GetMapping("/seller")
    public ResponseEntity<List<CreateSellerRequestDTO>> getAllSellers(){
        LOGGER.info("Getting All Sellers");
        return ResponseEntity.ok(adminService.getAllSellers());
    }

    @DeleteMapping("/seller/{id}")
    public ResponseEntity<ResponseDTO> deleteSeller(@PathVariable Long id) throws NotFoundException {
        return ResponseEntity.ok(adminService.deleteSeller(id));
    }


}
