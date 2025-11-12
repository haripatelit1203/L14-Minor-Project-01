package com.example.L14_minor_project_01.Service;

import com.example.L14_minor_project_01.DTO.PasswordReqDto;
import com.example.L14_minor_project_01.DTO.SignUpResponse;
import com.example.L14_minor_project_01.DTO.UserDto;
import com.example.L14_minor_project_01.Entity.Role;
import com.example.L14_minor_project_01.Entity.User;
import com.example.L14_minor_project_01.Exception.NotFoundException;
import com.example.L14_minor_project_01.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class PublicService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RedisTemplate<String,String> redisTemplate;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public SignUpResponse createUser(UserDto userDto){

        User user  = new User();
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setRole(Role.CUSTOMER);
        userRepo.save(user);

        String token = UUID.randomUUID().toString();
        String key = "password"+token;
        String value = userDto.getEmail();
        redisTemplate.opsForValue().set(key,value,2, TimeUnit.MINUTES);

        String resetUrl = "localhost:8080/public/password-reset/"+token;
        // Trigger Password Reset and Email Verification
        SignUpResponse response = new SignUpResponse();
        response.setMsg("User Created");
        response.setLink(resetUrl);
        return  response;

    }

    public String resetPassword(PasswordReqDto passwordReqDto, String token) throws NotFoundException {
        String key = "password"+token;
        String value = redisTemplate.opsForValue().get(key);
        if(value == null || !value.equals(passwordReqDto.getEmail())){
            throw new NotFoundException("Invalid Token");
        }
        User user = userRepo.findByEmail(passwordReqDto.getEmail());
        user.setPassword(passwordEncoder.encode(passwordReqDto.getNewPassword()));
        userRepo.save(user);
        System.out.println(passwordReqDto.getNewPassword());
        return "Password Updated";
    }
}
