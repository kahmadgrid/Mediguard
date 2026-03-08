package com.kamal.project.mediguard.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalTime;

@Entity
@Data
@Table(name = "prescription")
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String contentType;

    private byte[] data;

    private LocalTime uploadAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}
