package com.example.ponos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "artists")
public class Artist{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String role = "ROLE_ARTIST";

}
