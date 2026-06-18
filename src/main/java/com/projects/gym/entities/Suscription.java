package com.projects.gym.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "suscriptions")
public class Suscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
}
