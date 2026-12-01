package br.edu.ifba.prg04api.controller;

import br.edu.ifba.prg04api.dto.UsuarioRequestDTO;
import br.edu.ifba.prg04api.dto.UsuarioResponseDTO;
import br.edu.ifba.prg04api.dto.UsuarioUpdateRequestDTO;
import br.edu.ifba.prg04api.service.UsuarioIService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Camada 2: endpoints REST. Base: http://localhost:8080/usuarios
 * Recebe RequestDTOs e devolve ResponseDTOs. Erros são tratados no GlobalExceptionHandler.
 */
@RestController
@RequestMapping(path = "/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioIService usuarioService;

    /** Lista todos os usuários. @return 200 */
    @GetMapping(path = "/findall", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UsuarioResponseDTO>> findAll() {
        return ResponseEntity.status(HttpStatus.OK).body(usuarioService.findAll());
    }

    /** Busca por id. @return 200 ou 404 */
    @GetMapping(path = "/findbyid/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UsuarioResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(usuarioService.findById(id));
    }

    /** Cria usuário. @return 201, 400 (validação) ou 409 (e-mail repetido) */
    @PostMapping(path = "/save", consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UsuarioResponseDTO> save(@Valid @RequestBody UsuarioRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.save(dto));
    }

    /** Atualiza usuário (id no corpo). @return 200, 400, 404 ou 409 */
    @PutMapping(path = "/update", consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UsuarioResponseDTO> update(@Valid @RequestBody UsuarioUpdateRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.OK).body(usuarioService.update(dto));
    }

    /** Exclui por id. @return 204 ou 404 */
    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        usuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
