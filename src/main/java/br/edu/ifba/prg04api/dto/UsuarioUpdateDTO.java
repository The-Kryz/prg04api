package br.edu.ifba.prg04api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** DTO de ENTRADA do PUT /update: igual ao de cadastro, mas exige o id. */
public record UsuarioUpdateDTO(

        @NotNull(message = "O id é obrigatório")
        @Positive(message = "O id deve ser um número positivo")
        Long id,

        @NotBlank(message = "O nome é obrigatório")
        @Size(min = 2, max = 120, message = "O nome deve ter entre 2 e 120 caracteres")
        String nome,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "E-mail inválido")
        @Size(max = 150, message = "O e-mail deve ter no máximo 150 caracteres")
        String email) {
}
