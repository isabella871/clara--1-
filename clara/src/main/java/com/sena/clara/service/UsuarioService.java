package com.sena.clara.service;

import com.sena.clara.dto.UsuarioRequestDTO;
import com.sena.clara.dto.UsuarioResponseDTO;
import com.sena.clara.entity.Usuario;
import com.sena.clara.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//lógica principal del negocio
//reglas, validaciones complejas, orquestacion de repos

@Service
// Genera un constructor que incluye parámetros para los campos CON final y @NonNull
@RequiredArgsConstructor
@Transactional
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    // @Transaccional deshacer todos los cambios de una transacción en la base de datos si ocurre un error, manteniendo la consistencia
    @Transactional // Abre la transacción, si falla, hace rollback
    public UsuarioResponseDTO crearUsuario(UsuarioRequestDTO usuarioRequestDTO) {
        UsuarioResponseDTO response = new UsuarioResponseDTO();
        Usuario usuario = new Usuario();
        usuario.setNombre(usuarioRequestDTO.getNombre());
        usuario.setEdad(usuarioRequestDTO.getEdad());
        usuario.setCorreo(usuarioRequestDTO.getCorreo());

        usuarioRepository.save(usuario);

        response.setId(usuario.getId());
        response.setNombre(usuario.getNombre());
        response.setEdad(usuario.getEdad());
        response.setCorreo(usuario.getCorreo());

        return response;
    }


    @Transactional
    public List<UsuarioResponseDTO> listarUsuarios() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        List<UsuarioResponseDTO> response = new ArrayList<>();

        for (Usuario usuario : usuarios) {
            UsuarioResponseDTO responseDTO = new UsuarioResponseDTO();
            responseDTO.setId(usuario.getId());
            responseDTO.setNombre(usuario.getNombre());
            responseDTO.setEdad(usuario.getEdad());
            responseDTO.setCorreo(usuario.getCorreo());

            response.add(responseDTO);
        }
        return response;
    }


    @Transactional
    public Optional<UsuarioResponseDTO> obtenerPorId(Long id) {
        Optional<Usuario> usuarioEncontrado = usuarioRepository.findById(id);

        if (usuarioEncontrado.isPresent()) {
            Usuario usuario = usuarioEncontrado.get();
            UsuarioResponseDTO response = new UsuarioResponseDTO();
            response.setId(usuario.getId());
            response.setNombre(usuario.getNombre());
            response.setEdad(usuario.getEdad());
            response.setCorreo(usuario.getCorreo());

            return Optional.of(response);
        } else {
            return Optional.empty();
        }
    }


    @Transactional
    public Boolean eliminarUsuario(Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }


    @Transactional
    public Optional<UsuarioResponseDTO> actualizarUsuario(Long id, UsuarioRequestDTO usuarioRequestDTO) {
        Optional<Usuario> usuarioEncontrado = usuarioRepository.findById(id);
        if (usuarioEncontrado.isPresent()) {
            Usuario usuario = usuarioEncontrado.get(); // Sobreescrbiendo los campos
            usuario.setNombre(usuarioRequestDTO.getNombre());
            usuario.setEdad(usuarioRequestDTO.getEdad());
            usuario.setCorreo(usuarioRequestDTO.getCorreo());
            Usuario usuarioActualizado = usuarioRepository.save(usuario);

            UsuarioResponseDTO response = new UsuarioResponseDTO();
            response.setId(usuarioActualizado.getId());
            response.setNombre(usuarioActualizado.getNombre());
            response.setEdad(usuarioActualizado.getEdad());
            response.setCorreo(usuarioActualizado.getCorreo());

            return Optional.of(response);
        } else {
            return Optional.empty();
        }
    }
}
