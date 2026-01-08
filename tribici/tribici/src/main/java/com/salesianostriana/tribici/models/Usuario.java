package com.salesianostriana.tribici.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name= "usuarios")
public class Usuario {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private int numTarjeta;

    private String pin;

    private double saldo;


    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
    private List<Uso> usos = new ArrayList<>();
}
