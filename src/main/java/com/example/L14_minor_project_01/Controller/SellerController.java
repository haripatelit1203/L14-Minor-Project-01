package com.example.L14_minor_project_01.Controller;

import com.example.L14_minor_project_01.DTO.CreateResponseDTO;
import com.example.L14_minor_project_01.DTO.ProductDTO;
import com.example.L14_minor_project_01.DTO.ResponseDTO;
import com.example.L14_minor_project_01.Entity.User;
import com.example.L14_minor_project_01.Exception.NotFoundException;
import com.example.L14_minor_project_01.Service.SellerService;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/seller")
public class SellerController {

    private static Logger LOGGER = LoggerFactory.getLogger(SellerController.class);

    @Value("${image.upload.home}")
    private String imageUploadHome;

    @Value("${static.domain.name}")
    private String staticDomainName;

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
    public ResponseEntity<ResponseDTO> updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO) throws NotFoundException{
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

    @PostMapping("/product/image")
    public ResponseEntity<String> imageUpload(@RequestParam MultipartFile file) {
        LOGGER.info("File Name: {}", file.getOriginalFilename());

        // Directory from properties
        String uploadDir = imageUploadHome;
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs(); // create directory if missing
        }

        // Generate unique file name
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        String uploadPath = uploadDir + File.separator + fileName;

        try {
            // Save file to disk
            file.transferTo(new File(uploadPath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file " + fileName, e);
        }

        // Build public URL
        String fileUrl = staticDomainName + "content/" + fileName;

        // Return URL in response
        return ResponseEntity.ok(fileUrl);
    }

    @PostMapping("/product/bulk")
    public ResponseEntity<List<CreateResponseDTO>> createProductInBulk(@RequestParam MultipartFile file) throws IOException {
        LOGGER.info("File Name:{}", file.getOriginalFilename());
         List<CreateResponseDTO> responseDTOList = new ArrayList<>();
        BufferedReader fileReader = new BufferedReader(new InputStreamReader(file.getInputStream()));
        CSVParser csvParser = new CSVParser(fileReader, CSVFormat.DEFAULT.withFirstRecordAsHeader().withIgnoreHeaderCase().withTrim());
        List<CSVRecord> csvRecords = csvParser.getRecords();
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        for (CSVRecord csvRecord : csvRecords){
            ProductDTO requestDTO = new ProductDTO();
            requestDTO.setName(csvRecord.get("name"));
            requestDTO.setDescription(csvRecord.get("description"));
            requestDTO.setPrice(Double.valueOf(csvRecord.get("price")));
            requestDTO.setActive(Boolean.valueOf(csvRecord.get("active")));
            requestDTO.setImageUrl(csvRecord.get("imageUrl"));
            requestDTO.setCategoryId(Long.valueOf(csvRecord.get("categoryId")));
            CreateResponseDTO responseDTO = sellerService.createProduct(requestDTO);
            responseDTOList.add(responseDTO);
        }
        return ResponseEntity.ok(responseDTOList);
    }


}

