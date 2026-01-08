package com.alura.forohub.infra.secutity;

import com.alura.forohub.domain.usuario.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {


    private final String secret = "miSuperSecreto";

    public String generarToken(Usuario usuario) {
        return JWT.create()
                .withIssuer("forohub")
                .withSubject(usuario.getUsername()) // correo electrónico
                .withExpiresAt(expiracion())
                .sign(Algorithm.HMAC256(secret));
    }

    public String getSubject(String tokenJWT) {
        return JWT.require(Algorithm.HMAC256(secret))
                .withIssuer("forohub")
                .build()
                .verify(tokenJWT)
                .getSubject();
    }

    private Instant expiracion() {
        return LocalDateTime.now()
                .plusHours(2)
                .toInstant(ZoneOffset.of("-03:00"));
    }







}





