package br.edu.ifba.prg04api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/** DTO de ENTRADA do PUT /update: igual ao de cadastro, mas exige o id. */
public record UsuarioUpdateDTO(

        @NotNull(message = "O id é obrigatório")
        Long id,

        @NotBlank(message = "O nome é obrigatório")
        String nome,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "E-mail inválido")
        String email) {
}
