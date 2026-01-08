package com.alura.forohub.domain.usuario;

public record DatosUsuario(
        String nombre,
        String correo_electronico,
        String contrasena,
        String perfiles

) {
}
