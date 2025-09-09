package com.iwbar.microtrening.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "app_User")
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "passport")
    private String passport;

}
