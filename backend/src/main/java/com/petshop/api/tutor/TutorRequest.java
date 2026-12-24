package com.petshop.api.tutor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TutorRequest (
    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 120, message = "O nome deve ter no máximo 120 caracteres")
    String nome,

    @Size(max = 20, message = "O telefone deve ter no máximo 20 caracteres")
    String telefone,

    @Email(message = "E-mail inválido")
    @Size(max = 120, message = "O e-mail deve ter no máximo 120 caracteres")
    String email,

    @Size(max = 20, message = "O documento deve ter no máximo 20 caracteres")
    String documento
) {
    public TutorRequest {
        nome = emBrancoParaNulo(nome);
        telefone = emBrancoParaNulo(telefone);
        email = emBrancoParaNulo(email);
        documento = documento == null ? null : emBrancoParaNulo(documento.replaceAll("\\D", ""));
    }

    private static String emBrancoParaNulo(String texto) {
        if(texto == null || texto.isBlank()) {
            return null;
        }
        return texto.strip();
    }
}