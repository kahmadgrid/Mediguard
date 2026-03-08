package com.kamal.project.mediguard.controller;

import com.kamal.project.mediguard.dto.AllergyResponse;
import com.kamal.project.mediguard.dto.LoginRequest;
import com.kamal.project.mediguard.dto.UserRequest;
import com.kamal.project.mediguard.dto.UserResponse;
import com.kamal.project.mediguard.model.Allergy;
import com.kamal.project.mediguard.model.User;
import com.kamal.project.mediguard.repository.UserRepository;
import com.kamal.project.mediguard.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;

    }

    @PostMapping("/register")
    public String registerUser(@Valid @RequestBody UserRequest userRequest){
        return userService.registerUser(userRequest);
    }

    @PostMapping("/login")
    public String loginUser(@Valid @RequestBody LoginRequest loginRequest){
        return userService.loginUser(loginRequest);
    }

    @GetMapping("/profile")
    public UserResponse getProfile(){
        return userService.getProfile();
    }


    @PutMapping("/profile")
    public String updateProfile(UserRequest req){
        return userService.updateProfile(req);
    }

    @PostMapping("/allergies")
    public String addAllergies(@RequestParam String allergy){
        return userService.addAllergy(allergy);
    }
    @GetMapping("/allergies")
    public List<AllergyResponse> getAllergies(){
        return userService.getAllergies();
    }

    @DeleteMapping("/allergies/{allergy_id}")
    public String deleteAllergies(@PathVariable("allergy_id") Long allergyId){
        return userService.deleteAllergy(allergyId);
    }


}
