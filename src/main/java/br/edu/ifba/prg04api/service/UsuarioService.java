package br.edu.ifba.prg04api.service;

import br.edu.ifba.prg04api.dto.UsuarioRequestDTO;
import br.edu.ifba.prg04api.dto.UsuarioResponseDTO;
import br.edu.ifba.prg04api.dto.UsuarioUpdateRequestDTO;
import br.edu.ifba.prg04api.entity.Usuario;
import br.edu.ifba.prg04api.exception.ConflitoException;
import br.edu.ifba.prg04api.exception.RecursoNaoEncontradoException;
import br.edu.ifba.prg04api.mapper.UsuarioMapper;
import br.edu.ifba.prg04api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Camada 3: regras de negócio. Recebe e devolve DTOs; a entidade fica restrita a service/repository. */
@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> findAll() {
        return usuarioMapper.toResponseList(usuarioRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioResponseDTO findById(Long id) {
        return usuarioMapper.toResponse(buscarOuFalhar(id));
    }

    @Override
    @Transactional
    public UsuarioResponseDTO save(UsuarioRequestDTO dto) {
        if (usuarioRepository.existsByEmail(dto.email().trim())) {
            throw new ConflitoException("E-mail já cadastrado: " + dto.email());
        }
        log.info("Salvando usuário {}", dto.email());
        Usuario salvo = usuarioRepository.save(usuarioMapper.toEntity(dto));
        return usuarioMapper.toResponse(salvo);
    }

    @Override
    @Transactional
    public UsuarioResponseDTO update(UsuarioUpdateRequestDTO dto) {
        Usuario existente = buscarOuFalhar(dto.id()); // 404 se não existir

        // 409 se o e-mail novo já pertence a OUTRO usuário
        usuarioRepository.findByEmail(dto.email().trim())
                .filter(outro -> !outro.getId().equals(existente.getId()))
                .ifPresent(outro -> {
                    throw new ConflitoException("E-mail já cadastrado: " + dto.email());
                });

        usuarioMapper.updateEntity(existente, dto);
        return usuarioMapper.toResponse(usuarioRepository.save(existente));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        usuarioRepository.delete(buscarOuFalhar(id)); // 404 se não existir
    }

    private Usuario buscarOuFalhar(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado: " + id));
    }
}
