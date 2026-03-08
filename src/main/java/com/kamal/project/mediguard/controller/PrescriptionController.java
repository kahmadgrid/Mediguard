package com.kamal.project.mediguard.controller;

import com.kamal.project.mediguard.repository.PrescriptionRepository;
import com.kamal.project.mediguard.service.UserPrescriptionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/prescription")
public class PrescriptionController {
    private final UserPrescriptionService userPrescriptionService;

    public PrescriptionController(UserPrescriptionService userPrescriptionService){
        this.userPrescriptionService = userPrescriptionService;
    }
    @PostMapping("/upload")
    public String uploadPrescription(@RequestParam("file")MultipartFile file){
        return userPrescriptionService.uploadPrescription(file);
    }
}
