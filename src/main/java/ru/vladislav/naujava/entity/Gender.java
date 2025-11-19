package ru.vladislav.naujava.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "genders")
public class Gender {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", nullable = false, length = 10)
    private String code;

    @Column(name = "name", nullable = false, length = 20)
    private String name;
}