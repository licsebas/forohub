package com.alura.forohub.Controller;

import com.alura.forohub.domain.usuario.DatosLogin;
import com.alura.forohub.domain.usuario.DatosTokenJWT;
import com.alura.forohub.domain.usuario.Usuario;
import com.alura.forohub.infra.secutity.TokenService;
import jakarta.validation.Valid;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")

public class AutenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
   private TokenService tokenService;

    @PostMapping
    public ResponseEntity login(@RequestBody @Valid DatosLogin datos) {

        Authentication authToken = new UsernamePasswordAuthenticationToken(
                datos.correoElectronico(),
                datos.contrasena()
        );

        Authentication authentication = authenticationManager.authenticate(authToken);

        Usuario usuario = (Usuario) authentication.getPrincipal(); // ✅ AHORA SÍ

        String tokenJWT = tokenService.generarToken(usuario);

        return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
    }



}
