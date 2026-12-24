package com.petshop.api.tutor;

import java.time.Instant;

public record TutorResponse(
        Long id,
        String nome,
        String telefone,
        String email,
        String documento,
        Instant criadoEm
) {

    public static TutorResponse from(Tutor tutor) {
        return new TutorResponse(
                tutor.getId(),
                tutor.getNome(),
                tutor.getTelefone(),
                tutor.getEmail(),
                tutor.getDocumento(),
                tutor.getCriadoEm()
        );
    }
}