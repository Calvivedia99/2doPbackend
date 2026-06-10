package com.gestortramites.services;

import com.gestortramites.dto.AuthResponse;
import com.gestortramites.dto.CrearUsuarioAdminRequest;
import com.gestortramites.dto.LoginRequest;
import com.gestortramites.dto.RegisterClienteRequest;
import com.gestortramites.models.Rol;
import com.gestortramites.models.Usuario;
import com.gestortramites.repositories.RolRepository;
import com.gestortramites.repositories.UsuarioRepository;
import com.gestortramites.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private RolRepository rolRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtils jwtUtils;

    public AuthResponse registrarCliente(RegisterClienteRequest req) {
        if (usuarioRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        Rol rol = rolRepository.findByNombre("Cliente")
                .orElseThrow(() -> new IllegalStateException("Rol 'Cliente' no encontrado"));

        Usuario u = new Usuario();
        u.setNombre(req.getNombre());
        u.setApellido(req.getApellido());
        u.setEmail(req.getEmail());
        u.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        u.setRolId(rol.getId());
        u.setTipo("cliente");
        u.setTelefono(req.getTelefono());
        u.setDni(req.getDni());
        u.setDireccion(req.getDireccion());
        u.setActivo(true);
        u.setFechaRegistro(LocalDateTime.now());

        return construirAuthResponse(usuarioRepository.save(u), rol);
    }

    public Usuario crearUsuarioPorAdmin(CrearUsuarioAdminRequest req) {
        if (usuarioRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        String nombreRol = capitalizar(req.getTipo());
        Rol rol = rolRepository.findByNombre(nombreRol)
                .orElseThrow(() -> new IllegalStateException("Rol no encontrado: " + nombreRol));

        Usuario u = new Usuario();
        u.setNombre(req.getNombre());
        u.setApellido(req.getApellido());
        u.setEmail(req.getEmail());
        u.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        u.setRolId(rol.getId());
        u.setDepartamentosIds(req.getDepartamentosIds());
        u.setTipo(req.getTipo());
        u.setTelefono(req.getTelefono());
        u.setActivo(true);
        u.setFechaRegistro(LocalDateTime.now());

        return usuarioRepository.save(u);
    }

    public AuthResponse login(LoginRequest req) {
        Usuario u = usuarioRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Credenciales inválidas"));

        if (!u.isActivo()) {
            throw new IllegalArgumentException("Usuario inactivo. Contacte al administrador");
        }

        if (!passwordEncoder.matches(req.getPassword(), u.getPasswordHash())) {
            throw new IllegalArgumentException("Credenciales inválidas");
        }

        Rol rol = rolRepository.findById(u.getRolId())
                .orElseThrow(() -> new IllegalStateException("Rol del usuario no existe"));

        u.setUltimoAcceso(LocalDateTime.now());
        usuarioRepository.save(u);

        return construirAuthResponse(u, rol);
    }

    private AuthResponse construirAuthResponse(Usuario u, Rol rol) {
        String token = jwtUtils.generarToken(u.getId(), u.getEmail(), rol.getNombre());
        return new AuthResponse(token, "Bearer", u.getEmail(),
                u.getNombre() + " " + u.getApellido(), rol.getNombre(), u.getId());
    }

    private String capitalizar(String tipo) {
        if (tipo == null || tipo.isEmpty()) return tipo;
        return Character.toUpperCase(tipo.charAt(0)) + tipo.substring(1).toLowerCase();
    }
}
