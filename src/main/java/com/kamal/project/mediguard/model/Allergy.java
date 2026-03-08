package com.kamal.project.mediguard.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "allergies")
@Data
public class Allergy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
