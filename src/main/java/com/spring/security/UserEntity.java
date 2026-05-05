package com.spring.security;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "Username")
    private String username;
    @Column(name = "Password")
    private String password;

    @Column(name = "Status")
    private Boolean itsActive;

    @Column(name = "Role")
    @Enumerated(EnumType.STRING)
    private Role role;


}
