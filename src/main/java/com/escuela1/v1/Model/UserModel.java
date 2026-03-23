package com.escuela1.v1.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_name", length = 40, nullable = false, unique = true)
    private String username;

    @Column(name = "user_password", length = 20, nullable = false)
    private String password;

    @Column(name = "user_email", length = 50, nullable = false)
    private String email;

}