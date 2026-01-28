package com.example.APISuraG8Usuarios.servicios;

import com.example.APISuraG8Usuarios.modelos.Usuario;
import com.example.APISuraG8Usuarios.repositorios.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio con toda la lógica de negocio para usuarios
 */
@Service
public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    /**
     * Registrar un nuevo usuario
     */
    public Usuario registrarUsuario(Usuario usuario) throws Exception {
        try {
            // Validar que el correo no exista
            if (usuario.getCorreo() != null && 
                usuarioRepositorio.existsByCorreo(usuario.getCorreo())) {
                throw new Exception("El correo ya está registrado");
            }
            
            // Si no se especifica rol, asignar "USUARIO" por defecto
            if (usuario.getRol() == null || usuario.getRol().isEmpty()) {
                usuario.setRol("USUARIO");
            }
            
            // Guardar el usuario
            return usuarioRepositorio.save(usuario);
            
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    /**
     * Autenticar usuario (login)
     */
    public Usuario autenticarUsuario(String correo, String contraseña) throws Exception {
        try {
            Optional<Usuario> usuarioEncontrado = 
                usuarioRepositorio.findByCorreoAndContraseña(correo, contraseña);
            
            if (usuarioEncontrado.isPresent()) {
                return usuarioEncontrado.get();
            } else {
                throw new Exception("Correo o contraseña incorrectos");
            }
            
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    /**
     * Obtener todos los usuarios
     */
    public List<Usuario> obtenerTodosLosUsuarios() throws Exception {
        try {
            return usuarioRepositorio.findAll();
        } catch (Exception error) {
            throw new Exception("Error al consultar los usuarios: " + error.getMessage());
        }
    }

    /**
     * Buscar usuario por ID
     */
    public Usuario buscarUsuarioPorId(Integer id) throws Exception {
        try {
            Optional<Usuario> usuarioEncontrado = usuarioRepositorio.findById(id);
            
            if (usuarioEncontrado.isPresent()) {
                return usuarioEncontrado.get();
            } else {
                throw new Exception("Usuario no encontrado con ID: " + id);
            }
            
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    /**
     * Actualizar un usuario existente
     */
    public Usuario actualizarUsuario(Integer id, Usuario usuarioActualizado) throws Exception {
        try {
            // Verificar que el usuario existe
            Optional<Usuario> usuarioExistente = usuarioRepositorio.findById(id);
            
            if (!usuarioExistente.isPresent()) {
                throw new Exception("Usuario no encontrado con ID: " + id);
            }
            
            Usuario usuario = usuarioExistente.get();
            
            // Actualizar solo los campos que vienen del frontend
            if (usuarioActualizado.getNombre() != null) {
                usuario.setNombre(usuarioActualizado.getNombre());
            }
            if (usuarioActualizado.getCorreo() != null) {
                // Validar que el nuevo correo no esté en uso por otro usuario
                Optional<Usuario> usuarioConMismoCorreo = 
                    usuarioRepositorio.findByCorreo(usuarioActualizado.getCorreo());
                
                if (usuarioConMismoCorreo.isPresent() && 
                    !usuarioConMismoCorreo.get().getId().equals(id)) {
                    throw new Exception("El correo ya está en uso por otro usuario");
                }
                usuario.setCorreo(usuarioActualizado.getCorreo());
            }
            if (usuarioActualizado.getContraseña() != null) {
                usuario.setContraseña(usuarioActualizado.getContraseña());
            }
            if (usuarioActualizado.getRol() != null) {
                usuario.setRol(usuarioActualizado.getRol());
            }
            if (usuarioActualizado.getTelefono() != null) {
                usuario.setTelefono(usuarioActualizado.getTelefono());
            }
            
            // Guardar cambios
            return usuarioRepositorio.save(usuario);
            
        } catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    /**
     * Eliminar un usuario
     */
    public void eliminarUsuario(Integer id) throws Exception {
        try {
            // Verificar que el usuario existe
            if (!usuarioRepositorio.existsById(id)) {
                throw new Exception("Usuario no encontrado con ID: " + id);
            }
            
            usuarioRepositorio.deleteById(id);
            
        } catch (Exception error) {
            throw new Exception("Error al eliminar el usuario: " + error.getMessage());
        }
    }
}
