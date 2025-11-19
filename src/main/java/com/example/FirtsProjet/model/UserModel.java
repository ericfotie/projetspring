package com.example.FirtsProjet.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="USERS")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "name")
    private String name;

    @Column(name = "prenom")
    private String prenom;

    @Column(name = "email")
    private  String email;

    @Column(name = "number")
    private int number;

}
