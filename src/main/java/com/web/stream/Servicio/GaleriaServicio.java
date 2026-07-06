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

    public void eliminarElemento(Long id) {
        galeriaRepositorio.deleteById(id);
    }
}