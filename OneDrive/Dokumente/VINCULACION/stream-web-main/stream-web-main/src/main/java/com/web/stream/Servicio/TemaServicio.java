package com.web.stream.Servicio;

import com.web.stream.Objetos.Tema;
import com.web.stream.Repositorios.TemaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TemaServicio {

    @Autowired
    private TemaRepositorio temaRepositorio;

    public List<Tema> obtenerTodosLosTemas() {
        return temaRepositorio.findAll();
    }

    public Optional<Tema> obtenerTemaPorId(Long id) {
        return temaRepositorio.findById(id);
    }

    public Tema guardarTema(Tema tema) {
        return temaRepositorio.save(tema);
    }

    public void eliminarTema(Long id) {
        temaRepositorio.deleteById(id);
    }
}