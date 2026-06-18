package com.projects.gym.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private Boolean active;
    @ManyToOne()
    @JoinColumn(name = "suscription_id")
    private Suscription suscription;
    private LocalDateTime created_at;
}
