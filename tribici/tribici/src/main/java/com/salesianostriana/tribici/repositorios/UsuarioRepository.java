package com.salesianostriana.tribici.repositorios;

import com.salesianostriana.tribici.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
