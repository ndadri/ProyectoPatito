package org.lenguajes.proyectopatito.controller;

import org.lenguajes.proyectopatito.model.Producto;
import org.lenguajes.proyectopatito.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    // Endpoint para listar todos los productos: http://localhost:8080/api/productos
    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    // Endpoint para guardar un producto de prueba
    @PostMapping("/crear-prueba")
    public Producto crearProductoPrueba() {
        Producto p = new Producto("Patito de Goma Elegante", 9.99);
        return productoRepository.save(p);
    }
}