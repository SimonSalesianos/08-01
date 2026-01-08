package com.salesianostriana.tribici.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Estacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int numero;
    private String nombre;
    private String coordenadas;
    private Integer capacidad;

    @OneToMany(mappedBy = "estacion", cascade = CascadeType.ALL)
    private List<Bicicleta> bicicletas = new ArrayList<>();

    @OneToMany(mappedBy = "estacionFin", cascade = CascadeType.ALL)
    private List<Uso> usos = new ArrayList<>();

}
