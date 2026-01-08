package com.alura.forohub.Controller;

import com.alura.forohub.domain.topico.*;
import com.alura.forohub.domain.usuario.Usuario;
import com.alura.forohub.domain.usuario.UsuarioRepository;
import com.alura.forohub.domain.topico.DatosActualizacionTopico;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topico")

public class TopicoContoller {

    @Autowired
    private TopicoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Transactional
    @PostMapping
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistrotopico datos) {

        // ⚠ Obtener el usuario por ID
        Usuario autor = usuarioRepository.getReferenceById(datos.idAutor());

        // ⚠ Crear el tópico usando constructor correcto
        Topico topico = new Topico(datos, autor);

        // ⚠ Guardar en la base de datos
        repository.save(topico);

        // ⚠ Devolver respuesta HTTP
        return ResponseEntity.ok("Tópico creado correctamente");
    }

    @GetMapping
    public ResponseEntity<Page<DatosListarTopicos>> topicosregistrados(   @PageableDefault(size = 10, sort = "fechaCreacion",
            direction = Sort.Direction.DESC) Pageable paginacion) {

        Page<DatosListarTopicos> page = repository.findAll(paginacion)
                .map(DatosListarTopicos::new); // ✅ ya funciona con el constructor que recibe Topico

        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id) {
        var topico = repository.getReferenceById(id);

        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @PutMapping
    @Transactional
    public ResponseEntity actualizar(@RequestBody @Valid DatosActualizacionTopico datos) {

        Topico topico = repository.getReferenceById(datos.id());
        topico.actualizarInformaciones(datos);

        return ResponseEntity.ok().build();
    }
    @Transactional
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        var topico = repository.getReferenceById(id);
        topico.eliminar();
    }


}












