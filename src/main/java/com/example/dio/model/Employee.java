package com.example.dio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "employee")
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_id")
    private Long id;

    @Column(name = "emp_name")
    @NotBlank(message = "Name must not be blank")
    private String name;

    @Column(name = "dept")
    @NotBlank(message = "Department must not be blank")
    private String department;

    @Column(name = "email")
    @Email(message = "Invalid email")
    private String email;

}
