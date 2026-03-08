package com.kamal.project.mediguard.config;

import com.kamal.project.mediguard.model.Role;
import com.kamal.project.mediguard.model.User;
import com.kamal.project.mediguard.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args){
        if(roleRepository.findByName("ROLE_USER").isEmpty()){
            List<User> users = new ArrayList<>();
            roleRepository.save(new Role(null,"ROLE_USER", users));
        }
        if(roleRepository.findByName("ROLE_ADMIN").isEmpty()){
            List<User> users = new ArrayList<>();
            roleRepository.save(new Role(null,"ROLE_ADMIN", users));
        }
    }
}
