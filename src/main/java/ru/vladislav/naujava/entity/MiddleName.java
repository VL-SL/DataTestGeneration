package ru.vladislav.naujava.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "middle_names")
public class MiddleName {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gender_id", nullable = false)
    private Gender gender;

    @Column(name = "name", nullable = false, length = 50)
    private String name;
}