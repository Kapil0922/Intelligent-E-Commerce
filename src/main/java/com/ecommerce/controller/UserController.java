package com.ecommerce.controller;

import com.ecommerce.dto.ApiResponse;
import com.ecommerce.dto.UserRequestDTO;
import com.ecommerce.dto.UserResponseDTO;
import com.ecommerce.entity.User;
import com.ecommerce.exception.ResourceAlreadyExistsException;
import com.ecommerce.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    private final  UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping
    public ResponseEntity<ApiResponse<UserResponseDTO>> createUser(@Valid @RequestBody UserRequestDTO request) {  // Without @Valid → validation won’t work (interview trap)

        UserResponseDTO response = userService.createUser(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true , response , "User Created Successfully"));
    }



    @GetMapping("/getAllUsers")
    public ApiResponse<List<UserResponseDTO>> getALlUsers(){

        return new ApiResponse<>(true , userService.getAllUsers() , "User List Fetched");
    }

    @GetMapping("/getByMail")
    public Optional<User> getUserByEmail(@RequestParam String email){
        if(userService.findByEmail(email).isPresent()){
            return userService.findByEmail(email);
        }
        throw new ResourceAlreadyExistsException("User with email " + email + " already exists");
    }


}
