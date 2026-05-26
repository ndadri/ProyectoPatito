package org.lenguajes.proyectopatito.repository;

import org.lenguajes.proyectopatito.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
    // Al heredar de JpaRepository, Spring creará los métodos CRUD automáticamente.
}