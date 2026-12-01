package br.edu.ifba.prg04api.repository;

import br.edu.ifba.prg04api.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/** Camada 4: acesso a dados. */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    List<Usuario> findByNome(String nome);

    boolean existsByEmail(String email);

    Optional<Usuario> findByEmail(String email);
}
