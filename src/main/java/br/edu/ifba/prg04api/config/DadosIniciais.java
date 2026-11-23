package br.edu.ifba.prg04api.config;

import br.edu.ifba.prg04api.entity.Usuario;
import br.edu.ifba.prg04api.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/** Popula o banco H2 (em memória) com os mesmos usuários da tela Admin. */
@Configuration
public class DadosIniciais {

    @Bean
    CommandLineRunner seed(UsuarioRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.saveAll(List.of(
                        new Usuario(null, "Paulo Everton", "paulo@ifba.edu.br"),
                        new Usuario(null, "Laíse Silva", "laise@exemplo.com"),
                        new Usuario(null, "Nina Gata", "nina@cats.com"),
                        new Usuario(null, "Gatito Mutley", "mutley@cats.com"),
                        new Usuario(null, "Chamex Peixe", "chamex@aqua.com")));
            }
        };
    }
}
