package com.example.APISuraG8Usuarios.repositorios;

import com.example.APISuraG8Usuarios.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {
    
    // Buscar usuario por correo (para login y registro)
    Optional<Usuario> findByCorreo(String correo);
    
    // Verificar si existe un usuario con ese correo
    boolean existsByCorreo(String correo);
    
    // Buscar por correo y contraseña (para autenticación)
    Optional<Usuario> findByCorreoAndContraseña(String correo, String contraseña);
}
