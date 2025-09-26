package com.sv.stayGo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sv.stayGo.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    
    // Buscar por email (lo usaremos para login)
    Optional<Usuario> findByEmail(String email);

    // Verificar si un email ya existe (para registro)
    boolean existsByEmail(String email);
}
