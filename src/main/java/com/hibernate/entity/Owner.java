package com.hibernate.entity;

import java.time.LocalDate;
import java.util.UUID;

import com.hibernate.enums.Gender;
import com.hibernate.enums.PetType;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="owner_table")
public class Owner {

    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
	private UUID id;

	@Column(name="first_name",nullable=false)
	private String firstName;

    @Column(name="last_name",nullable=false)
	private String lastName;

    @Enumerated(value=EnumType.STRING)
    @Column(nullable=false)
	private Gender gender;

    @Column(nullable=false)
	private String city;

    @Column(nullable=false)
	private String state;

    @Column(name="mobile_number",nullable=false,unique = true,length = 10)
	private String mobileNumber;

    @Column(name="email_id",nullable=false)
	private String emailId;

    @Column(name="pet_id",nullable=false)
	private int petId;

    @Column(name="pet_name",nullable=false)
	private String petName;

    @Column(name="pet_birth_date",nullable=false)
	private LocalDate petBirthDate;

    @Enumerated(value=EnumType.STRING)
    @Column(name="pet_gender",nullable=false)
	private Gender petGender;

    @Enumerated(value =EnumType.STRING)
    @Column(name="pet_type",nullable=false)
	private PetType petType;


}