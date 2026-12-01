package br.edu.ifba.prg04api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** DTO de ENTRADA para atualizar usuário (PUT /usuarios/update): igual ao de criação, mais o id. */
public record UsuarioUpdateRequestDTO(

        @NotNull(message = "O id é obrigatório")
        Long id,

        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 120, message = "O nome deve ter no máximo 120 caracteres")
        String nome,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "E-mail inválido")
        String email) {
}
