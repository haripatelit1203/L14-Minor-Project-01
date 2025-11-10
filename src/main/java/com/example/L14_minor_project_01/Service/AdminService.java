package com.example.L14_minor_project_01.Service;

import com.example.L14_minor_project_01.DTO.CreateCompnanyRequestDTO;
import com.example.L14_minor_project_01.DTO.CreateResponseDTO;
import com.example.L14_minor_project_01.DTO.CreateSellerRequestDTO;
import com.example.L14_minor_project_01.DTO.ResponseDTO;
import com.example.L14_minor_project_01.Entity.Company;
import com.example.L14_minor_project_01.Entity.Role;
import com.example.L14_minor_project_01.Entity.User;
import com.example.L14_minor_project_01.Exception.NotFoundException;
import com.example.L14_minor_project_01.Repo.CompanyRepo;
import com.example.L14_minor_project_01.Repo.UserRepo;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.HttpClientErrorException;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminService {

    @Autowired
    private CompanyRepo companyRepo;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public CreateResponseDTO createCompany(@RequestBody CreateCompnanyRequestDTO createCompnanyRequestDTO){
        Company company = new Company();
        company.setName(createCompnanyRequestDTO.getName());
        company.setActive(true);
        entityManager.persist(company);
        CreateResponseDTO createResponseDTO = new CreateResponseDTO();
        createResponseDTO.setId(company.getId());
        return createResponseDTO;
    }

    @Transactional
    public CreateResponseDTO createSeller(@RequestBody CreateSellerRequestDTO createSellerRequestDTO){
        Company company = companyRepo.findById(createSellerRequestDTO.getCompanyId()).get();
        if(company == null){
            throw new HttpClientErrorException(HttpStatus.BAD_REQUEST,"Company Not found");
        }
        User user = new User();
        user.setName(createSellerRequestDTO.getName());
        user.setCompany(company);
        user.setEmail(createSellerRequestDTO.getEmail());
        user.setRole(Role.SELLER);
        user.setPassword(passwordEncoder.encode(createSellerRequestDTO.getPassword()));
        entityManager.persist(user);
        CreateResponseDTO responseDTO = new CreateResponseDTO();
        responseDTO.setId(user.getId());
        return responseDTO;
    }

    public List<CreateSellerRequestDTO> getAllSellers(){
        List<User> userList = userRepo.findByRole(Role.SELLER);
        List<CreateSellerRequestDTO> result = new ArrayList<>();
        for (User user : userList){
            CreateSellerRequestDTO sellerRequestDTO = CreateSellerRequestDTO.builder()
                    .email(user.getEmail())
                    .name(user.getName())
                    .companyId(user.getCompany().getId())
                    .build();
            result.add(sellerRequestDTO);
        }
        return result;
    }

    public ResponseDTO deleteSeller(Long id) throws NotFoundException{
        User user = userRepo.findById(id).orElseThrow(()-> new NotFoundException("Seller Does Not Exist"));
        userRepo.deleteById(id);
        ResponseDTO responseDTO = new ResponseDTO();
        responseDTO.setMsg("Seller Deleted");
        responseDTO.setStatusCode("123-D");
        return responseDTO;
    }

}
