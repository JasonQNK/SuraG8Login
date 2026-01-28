package com.example.APISuraG8Usuarios.controladores;

import com.example.APISuraG8Usuarios.modelos.Usuario;
import com.example.APISuraG8Usuarios.servicios.UsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para gestionar usuarios
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio usuarioServicio;

    /**
     * POST /usuarios - Registrar un nuevo usuario
     */
    @PostMapping
    public ResponseEntity<?> registrarUsuario(@RequestBody Usuario usuario) {
        try {
            Usuario usuarioGuardado = usuarioServicio.registrarUsuario(usuario);
            
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(usuarioGuardado);
            
        } catch (Exception error) {
            Map<String, String> respuestaError = new HashMap<>();
            respuestaError.put("mensaje", error.getMessage());
            
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(respuestaError);
        }
    }

    /**
     * GET /usuarios - Obtener todos los usuarios
     */
    @GetMapping
    public ResponseEntity<?> obtenerTodosLosUsuarios() {
        try {
            List<Usuario> usuarios = usuarioServicio.obtenerTodosLosUsuarios();
            
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(usuarios);
            
        } catch (Exception error) {
            Map<String, String> respuestaError = new HashMap<>();
            respuestaError.put("mensaje", error.getMessage());
            
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(respuestaError);
        }
    }

    /**
     * GET /usuarios/{id} - Obtener un usuario por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerUsuarioPorId(@PathVariable Integer id) {
        try {
            Usuario usuario = usuarioServicio.buscarUsuarioPorId(id);
            
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(usuario);
            
        } catch (Exception error) {
            Map<String, String> respuestaError = new HashMap<>();
            respuestaError.put("mensaje", error.getMessage());
            
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(respuestaError);
        }
    }

    /**
     * PUT /usuarios/{id} - Actualizar un usuario
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarUsuario(
            @PathVariable Integer id,
            @RequestBody Usuario usuario,
            @RequestHeader(value = "rol-usuario", required = false) String rolUsuario) {
        
        try {
            // Validar permisos (solo ADMIN puede editar)
            if (rolUsuario == null || !rolUsuario.equals("ADMIN")) {
                Map<String, String> respuestaError = new HashMap<>();
                respuestaError.put("mensaje", "No tienes permisos para editar usuarios");
                
                return ResponseEntity
                        .status(HttpStatus.FORBIDDEN)
                        .body(respuestaError);
            }
            
            Usuario usuarioActualizado = usuarioServicio.actualizarUsuario(id, usuario);
            
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(usuarioActualizado);
            
        } catch (Exception error) {
            Map<String, String> respuestaError = new HashMap<>();
            respuestaError.put("mensaje", error.getMessage());
            
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(respuestaError);
        }
    }

    /**
     * DELETE /usuarios/{id} - Eliminar un usuario
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarUsuario(
            @PathVariable Integer id,
            @RequestHeader(value = "rol-usuario", required = false) String rolUsuario) {
        
        try {
            // Validar permisos (solo ADMIN puede eliminar)
            if (rolUsuario == null || !rolUsuario.equals("ADMIN")) {
                return ResponseEntity
                        .status(HttpStatus.FORBIDDEN)
                        .body("No tienes permisos para eliminar usuarios");
            }
            
            usuarioServicio.eliminarUsuario(id);
            
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("Usuario eliminado correctamente");
            
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
