package com.kamal.project.mediguard.service;


import com.kamal.project.mediguard.dto.AllergyResponse;
import com.kamal.project.mediguard.dto.LoginRequest;
import com.kamal.project.mediguard.dto.UserRequest;
import com.kamal.project.mediguard.dto.UserResponse;
import com.kamal.project.mediguard.model.Allergy;
import com.kamal.project.mediguard.model.Role;
import com.kamal.project.mediguard.model.User;
import com.kamal.project.mediguard.repository.AllergyRepository;
import com.kamal.project.mediguard.repository.RoleRepository;
import com.kamal.project.mediguard.repository.UserRepository;
import com.kamal.project.mediguard.security.JwtService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final AllergyRepository allergyRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, AllergyRepository allergyRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder, JwtService jwtService){
        this.userRepository = userRepository;
        this.allergyRepository = allergyRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }


    public String registerUser(UserRequest userRequest){
        User user = new User();
        user.setName(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());

        String encodedPassword = passwordEncoder.encode(userRequest.getPassword());
        user.setPassword(encodedPassword);

        Role role = roleRepository.findByName("ROLE_USER")
                        .orElseThrow(() -> new RuntimeException("Role not found"));
        user.setRole(role);

        userRepository.save(user);
        return "User registered successfully! |" + userRequest.getUsername();
    }

    public String loginUser(LoginRequest loginRequest){
        Optional<User> optionalUser = userRepository.findByEmail(loginRequest.getEmail());

        if(optionalUser.isEmpty()){
            throw new RuntimeException("User is not found");
        }
        User user = optionalUser.get();


        if(!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())){
            throw new RuntimeException("Invalid password");
        }

        // jwt token generation
        return jwtService.generateToken(user.getEmail());
    }
    public UserResponse getProfile(){
        User user = getCurrentUser();

        return mapToResponse(user);
    }

    public String updateProfile(UserRequest req){
        User user = getCurrentUser();
        user.setEmail(req.getEmail());
        String encodedPassword = passwordEncoder.encode(req.getPassword());
        user.setPassword(encodedPassword);
        user.setRole(user.getRole());
        user.setName(user.getName());
        userRepository.save(user);

        return "User updated!!";
    }
    private UserResponse mapToResponse(User user) {
        UserResponse res = new UserResponse();
        res.setId(user.getId());
        res.setEmail(user.getEmail());
        return res;
    }

    public String addAllergy(String allergy) {
        User user = getCurrentUser();
        Allergy allergy1 = new Allergy();
        allergy1.setName(allergy);
        allergy1.setUser(user);
        allergyRepository.save(allergy1);
        return "Allergy is added!" + " with id: " + allergy1.getId();
    }

    public String deleteAllergy(Long allergyId) {
        User user = getCurrentUser();
        return user.getAllergies()
                .stream()
                .filter(a -> Objects.equals(a.getId(), allergyId))
                .findFirst()
                .map(a -> {
                    user.getAllergies().remove(a);
                    allergyRepository.deleteById(a.getId());
                    return "Allergy " + a.getName() + " deleted successfully!";
                })
                .orElse("User not found");


    }
    public List<AllergyResponse> getAllergies() {
        User user = getCurrentUser();
        return user.getAllergies()
                .stream()
                .map(a -> new AllergyResponse(a.getId(), a.getName()))
                .toList();
    }


    private User getCurrentUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth == null || auth.getName() == null){
            throw new RuntimeException("Unauthorised user");
        }
        String email = auth.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(()-> new RuntimeException( "User not found"));
    }

}
