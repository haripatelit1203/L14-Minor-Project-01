package com.example.L14_minor_project_01.Service;

import com.example.L14_minor_project_01.DTO.CreateResponseDTO;
import com.example.L14_minor_project_01.DTO.ProductDTO;
import com.example.L14_minor_project_01.DTO.ResponseDTO;
import com.example.L14_minor_project_01.Entity.Category;
import com.example.L14_minor_project_01.Entity.Company;
import com.example.L14_minor_project_01.Entity.Product;
import com.example.L14_minor_project_01.Entity.User;
import com.example.L14_minor_project_01.Exception.NotFoundException;
import com.example.L14_minor_project_01.Repo.CategoryRepo;
import com.example.L14_minor_project_01.Repo.CompanyRepo;
import com.example.L14_minor_project_01.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SellerService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CompanyRepo companyRepo;

    @Autowired
    private CategoryRepo categoryRepo;

    public CreateResponseDTO createProduct(ProductDTO productDTO){
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Product product = new Product();
        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());
        product.setStock(productDTO.getStock());
        product.setDescription(productDTO.getDescription());
        product.setActive(productDTO.getActive());
        product.setImageUrl(productDTO.getImageUrl());

        Company company = user.getCompany();
        product.setCompany(company);

        Category category = categoryRepo.findById(productDTO.getCategoryId()).get();
        product.setCategory(category);

        product = productRepo.save(product);
        CreateResponseDTO createResponseDTO = new CreateResponseDTO();
        createResponseDTO.setMessage("Product Created Successfully");
        createResponseDTO.setId(product.getId());

        return createResponseDTO;
    }

    public List<ProductDTO> getProducts(){
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        List<Product> products = productRepo.findByCompany(user.getCompany());
        List<ProductDTO> result = new ArrayList<>();
        for(Product product : products){
            ProductDTO productDTO = ProductDTO.buildDTOFromProduct(product);
            result.add(productDTO);
        }
        return result;
    }

    @Transactional
    public ResponseDTO updateProduct(Long id, ProductDTO productDTO) throws NotFoundException {
        Product product = productRepo.findById(id).get();
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(product == null || !product.getCompany().equals(user.getCompany())){
            throw new NotFoundException("Product does not exist");
        }
        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());
        product.setStock(productDTO.getStock());
        product.setDescription(productDTO.getDescription());
        product.setActive(productDTO.getActive());
        product.setImageUrl(productDTO.getImageUrl());
        //productRepo.save(product);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setMsg("Updated Product");
        responseDTO.setStatusCode("123-U");
        return responseDTO;
    }

    public ResponseDTO deleteProduct(Long id) throws NotFoundException{
        Product product = productRepo.findById(id).orElseThrow(()-> new NotFoundException("Product Id is Wrong"));
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(product == null || !product.getCompany().equals(user.getCompany())){
            throw new NotFoundException("Product does not exist");
        }
        productRepo.deleteById(id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setMsg("Product Deleted");
        responseDTO.setStatusCode("123-D");
        return responseDTO;
    }

}
