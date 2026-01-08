package com.alura.forohub.domain.topico;

import com.alura.forohub.domain.usuario.DatosUsuario;
import com.alura.forohub.domain.usuario.Usuario;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

import java.time.LocalDateTime;

@Entity (name = "Topicos")
@Table(name = "topicos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")

public class Topico {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String mensaje;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    private String status;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    private String curso;
    private String respuestas;

    // Constructor para crear desde DTO + Usuario
    public Topico(DatosRegistrotopico datos, Usuario autor) {
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.fechaCreacion = LocalDateTime.now();
        this.status = datos.status();
        this.autor = autor;
        this.curso = datos.curso();
    }

    // Valores por defecto antes de persistir
    @PrePersist
    void prePersist() {
        if (this.fechaCreacion == null) {
            this.fechaCreacion = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = "ACTIVO";
        }

    }

    public void actualizarInformaciones(DatosActualizacionTopico datos) {

        if (datos.titulo() != null) {
            this.titulo = datos.titulo();
        }

        if (datos.mensaje() != null) {
            this.mensaje = datos.mensaje();
        }

        if (datos.status() != null) {
            this.status = datos.status();
        }

        if (datos.curso() != null) {
            this.curso = datos.curso();
        }

        if (datos.respuestas() != null) {
            this.respuestas = datos.respuestas();
        }
    }

public void eliminar() {
    this.status = "INACTIVO";
}




}







