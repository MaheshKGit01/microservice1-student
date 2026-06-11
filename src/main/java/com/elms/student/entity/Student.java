package com.elms.student.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")
    private String firstName;
    
    @Column(name ="last_name")
    private String lastName;
    
    private Integer age;
    
    @Column(unique = true)
    private String email;
    
    @Column(name ="phone_number")
    private String phoneNumber;
    
    private String address;

    private String createdBy;
    
    private String updatedBy;

    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
}