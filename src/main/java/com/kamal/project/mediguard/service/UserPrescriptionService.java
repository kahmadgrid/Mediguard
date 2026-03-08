package com.kamal.project.mediguard.service;

import com.kamal.project.mediguard.model.Prescription;
import com.kamal.project.mediguard.model.User;
import com.kamal.project.mediguard.repository.PrescriptionRepository;
import com.kamal.project.mediguard.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class UserPrescriptionService {
    private final PrescriptionRepository prescriptionRepository;
    private final UserRepository userRepository;

    public UserPrescriptionService(PrescriptionRepository prescriptionRepository, UserRepository userRepository) {
        this.prescriptionRepository = prescriptionRepository;
        this.userRepository = userRepository;
    }


    public String uploadPrescription(MultipartFile file){
        if(file.isEmpty()){
            throw new RuntimeException("file is empty..");
        }

        User user = getCurrentUser();

        try{
            Prescription prescription = new Prescription();
            prescription.setFileName(file.getOriginalFilename());
            prescription.setContentType(file.getContentType());
            prescription.setUploadAt(LocalTime.from(LocalDateTime.now()));
            prescription.setData(file.getBytes());
            prescription.setUser(user);

            prescriptionRepository.save(prescription);
            return "Prescription is uploaded Successfully!";

        } catch (IOException e) {
            throw new RuntimeException("Failed to upload prescription...");
        }

    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(()-> new RuntimeException("user not found"));
    }
}
