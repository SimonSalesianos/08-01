package com.salesianostriana.tribici.repositorios;

import com.salesianostriana.tribici.models.Bicicleta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BicicletaRepository extends JpaRepository<Bicicleta, Long> {
}
