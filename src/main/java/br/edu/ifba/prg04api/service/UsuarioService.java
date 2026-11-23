package br.edu.ifba.prg04api.service;

import br.edu.ifba.prg04api.entity.Usuario;
import br.edu.ifba.prg04api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/** Camada 3: regras de negócio. */
@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    private static final Logger log = LoggerFactory.getLogger(UsuarioService.class);

    private final UsuarioRepository usuarioRepository;

    @Override
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario findById(Long id) {
        return usuarioRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado: " + id));
    }

    @Override
    public Usuario save(Usuario usuario) {
        if (usuario == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados do usuário não preenchidos");
        }
        if (usuario.getId() != null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Usuário já existe (id informado). Use /update");
        }
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado");
        }
        log.info("Salvando usuário {}", usuario.getEmail());
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario update(Usuario usuario) {
        if (usuario == null || usuario.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe o id do usuário a atualizar");
        }
        Usuario existente = findById(usuario.getId());
        existente.setNome(usuario.getNome());
        existente.setEmail(usuario.getEmail());
        return usuarioRepository.save(existente);
    }

    @Override
    public void delete(Long id) {
        usuarioRepository.delete(findById(id)); // lança 404 se não existir
    }
}
