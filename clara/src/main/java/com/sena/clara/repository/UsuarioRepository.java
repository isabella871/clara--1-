package com.sena.clara.repository;

import com.sena.clara.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// contiene clases => interfaces que extienden JpaRepository, CrudRepository
// define operaciones crud
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}