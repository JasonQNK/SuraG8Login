package com.example.APISuraG8Usuarios.excepciones;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * Manejador global de excepciones
 * Adaptado al formato que espera el frontend React
 */
@ControllerAdvice
public class ManejadorGlobalExcepciones {

    /**
     * Maneja errores de acceso a la base de datos
     */
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<?> manejarErrorBaseDeDatos(DataAccessException error) {
        
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Error de conexión con la base de datos. Verifique la conexión.");
        
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(respuesta);
    }

    /**
     * Maneja errores de SQL
     */
    @ExceptionHandler(SQLException.class)
    public ResponseEntity<?> manejarErrorSQL(SQLException error) {
        
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Error en la consulta SQL. Verifique los parámetros.");
        
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(respuesta);
    }

    /**
     * Maneja argumentos inválidos
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> manejarArgumentosInvalidos(IllegalArgumentException error) {
        
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Parámetros inválidos en la solicitud");
        
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(respuesta);
    }

    /**
     * Maneja cualquier otra excepción
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> manejarErrorGeneral(Exception error) {
        
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Error interno del servidor: " + error.getMessage());
        
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(respuesta);
    }
}
