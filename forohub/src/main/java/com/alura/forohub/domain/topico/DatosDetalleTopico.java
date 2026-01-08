package com.alura.forohub.domain.topico;

import java.time.LocalDateTime;

public record DatosDetalleTopico(String titulo,
                                 String mensaje,
                                 String status,
                                 String curso,
                                 String respuestas,
                                 String autorNombre,
                                 LocalDateTime fechaCreacion  ) {

    public DatosDetalleTopico(Topico topico) {
        this(
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getStatus(),
                topico.getCurso(),
                topico.getRespuestas(),
                topico.getAutor().getUsername(),
                topico.getFechaCreacion()
        );


    }
}
