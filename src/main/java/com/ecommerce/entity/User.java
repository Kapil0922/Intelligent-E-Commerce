package com.ecommerce.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="users") //@Table? → control table name
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "Username is mandatory")  //validation annotation
    private String username;

    @Column(nullable = false)
    @Size(min = 4 , message = "Password must be at least 4 characters long")  //validation annotation
    private String password;

    @Column(nullable = false , unique = true)  //unique=true? → DB-level constraint
    @Email(message = "Email should be valid")  //validation annotation
    @NotBlank(message = "Email is mandatory")  //validation annotation
    private String email;

}
