package org.lenguajes.proyectopatito;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConexionController {

    @PersistenceContext
    private EntityManager entityManager;

    @GetMapping("/verificar-db")
    public String verificarConexion() {
        try {
            // Ejecuta una consulta nativa simple en SQL Server para validar la conexión
            Object resultado = entityManager.createNativeQuery("SELECT 1").getSingleResult();

            if (resultado != null) {
                return "<h1>¡Conexión Exitosa! " +
                        "</h1>" +
                        "<p>Spring Boot se comunicó correctamente con tu base de datos <strong>ProyectoPatitoDB</strong> en SQL Server.</p>";
            } else {
                return "<h1>Error 😕</h1><p>La base de datos no respondió como se esperaba.</p>";
            }
        } catch (Exception e) {
            return "<h1>Error de conexión ❌</h1><p>Hubo un problema al conectar a la base de datos: " + e.getMessage() + "</p>";
        }
    }
}