package br.edu.ifba.prg04api.mapper;

import br.edu.ifba.prg04api.dto.UsuarioRequestDTO;
import br.edu.ifba.prg04api.dto.UsuarioResponseDTO;
import br.edu.ifba.prg04api.dto.UsuarioUpdateRequestDTO;
import br.edu.ifba.prg04api.entity.Usuario;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Conversão entre Entity e DTOs (método de conversão equivalente ao ObjectMapper,
 * sem dependência extra). Centraliza o mapeamento: service e controller não montam objetos "na mão".
 */
@Component
public class UsuarioMapper {

    /** RequestDTO -> Entity (novo usuário, sem id). */
    public Usuario toEntity(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNome(dto.nome().trim());
        usuario.setEmail(dto.email().trim());
        return usuario;
    }

    /** Copia os dados do UpdateDTO para uma entidade já existente (o id não muda). */
    public void updateEntity(Usuario usuario, UsuarioUpdateRequestDTO dto) {
        usuario.setNome(dto.nome().trim());
        usuario.setEmail(dto.email().trim());
    }

    /** Entity -> ResponseDTO. */
    public UsuarioResponseDTO toResponse(Usuario usuario) {
        return new UsuarioResponseDTO(usuario.getId(), usuario.getNome(), usuario.getEmail());
    }

    /** Lista de Entity -> lista de ResponseDTO. */
    public List<UsuarioResponseDTO> toResponseList(List<Usuario> usuarios) {
        return usuarios.stream().map(this::toResponse).toList();
    }
}
