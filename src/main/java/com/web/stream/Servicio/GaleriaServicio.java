package com.web.stream.Servicio;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.web.stream.Objetos.Galeria;
import com.web.stream.Repositorios.GaleriaRepositorio;
import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class GaleriaServicio {

    @Autowired
    private GaleriaRepositorio galeriaRepositorio;

    public Galeria crearElemento(Galeria galeria) {
        return galeriaRepositorio.save(galeria);
    }

    public List<Galeria> obtenerTodos() {
        return galeriaRepositorio.findAll();
    }

    public Galeria actualizarElemento(Long id, Galeria datosNuevos) {
        return galeriaRepositorio.findById(id).map(galeria -> {
            galeria.setTipo(datosNuevos.getTipo());
            galeria.setUrl(datosNuevos.getUrl());
            galeria.setTitulo(datosNuevos.getTitulo());
            galeria.setDescripcion(datosNuevos.getDescripcion());
            return galeriaRepositorio.save(galeria);
        }).orElseThrow(() -> new RuntimeException("Elemento no encontrado"));
    }

    public void eliminarElemento(Long id) {
        galeriaRepositorio.deleteById(id);
    }
}