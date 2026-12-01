package br.edu.ifba.prg04api.dto;

/** DTO de SAÍDA: o que a API devolve ao cliente. A entidade nunca sai da API. */
public record UsuarioResponseDTO(Long id, String nome, String email) {
}
