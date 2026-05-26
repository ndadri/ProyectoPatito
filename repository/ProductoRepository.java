package org.lenguajes.proyectopatito.repository;

import org.lenguajes.proyectopatito.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Ya incluye métodos como save(), findAll(), findById(), deleteById()
}