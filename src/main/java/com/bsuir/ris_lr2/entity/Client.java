package com.bsuir.ris_lr2.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "clients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;
    
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;
    
    @Column(name = "middle_name", nullable = false, length = 100)
    private String middleName;
    
    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;
    
    @Column(name = "gender", nullable = false)
    private Boolean gender; // true - male, false - female
    
    @Column(name = "passport_series", nullable = false, length = 10)
    private String passportSeries;
    
    @Column(name = "passport_number", nullable = false, length = 20)
    private String passportNumber;
    
    @Column(name = "identity_number", length = 20)
    private String identityNumber;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "city_of_residence", nullable = false)
    private CityEnum cityOfResidence;
    
    @Column(name = "actual_address", nullable = false, length = 255)
    private String actualAddress;
    
    @Column(name = "home_phone", length = 20)
    private String homePhone;
    
    @Column(name = "mobile_phone", length = 20)
    private String mobilePhone;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "citizenship", nullable = false)
    private CitizenshipEnum citizenship;
    
    @Column(name = "military_obligation", nullable = false)
    private Boolean militaryObligation;
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

