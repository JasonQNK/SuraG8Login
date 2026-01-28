package com.example.APISuraG8Usuarios.controladores;

import com.example.APISuraG8Usuarios.modelos.Usuario;
import com.example.APISuraG8Usuarios.servicios.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/autenticacion")
public class AutenticacionControlador {

    @Autowired
    private UsuarioServicio usuarioServicio;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        try {
            String correo = credenciales.get("correo");
            String contraseña = credenciales.get("contraseña");
            
            // Validar que vengan los datos
            if (correo == null || correo.isEmpty() || 
                contraseña == null || contraseña.isEmpty()) {
                
                Map<String, String> respuestaError = new HashMap<>();
                respuestaError.put("mensaje", "Correo y contraseña son obligatorios");
                
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(respuestaError);
            }
            
            // Autenticar usuario
            Usuario usuarioAutenticado = usuarioServicio.autenticarUsuario(correo, contraseña);
            
            // El frontend espera el objeto usuario completo
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(usuarioAutenticado);
            
        } catch (Exception error) {
            // Error de autenticación
            Map<String, String> respuestaError = new HashMap<>();
            respuestaError.put("mensaje", error.getMessage());
            
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(respuestaError);
        }
    }
}
