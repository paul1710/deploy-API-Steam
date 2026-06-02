package com.web.stream.Controladores;

import com.web.stream.Objetos.Tema;
import com.web.stream.Repositorios.TemaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temas")
public class TemaControlador {

    @Autowired
    private TemaRepositorio temaRepositorio;

    @GetMapping
    public List<Tema> listarTemas() {
        return temaRepositorio.findAll();
    }

    @PostMapping
    public Tema guardarTema(@RequestBody Tema tema) {
        return temaRepositorio.save(tema);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tema> obtenerTemaPorId(@PathVariable Long id) {
        return temaRepositorio.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}