package com.alura.forohub.domain.topico;

import com.alura.forohub.domain.usuario.Usuario;

import java.time.LocalDateTime;

public record DatosListarTopicos(
        String titulo,
        String mensaje,
        String autorNombre,
        LocalDateTime fechaCreacion
) {
    // Constructor que recibe Topico
    public DatosListarTopicos(Topico topico) {
        this(
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getAutor().getUsername(),
                topico.getFechaCreacion()
        );
    }
}
