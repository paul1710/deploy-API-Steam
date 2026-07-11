package com.web.stream.Servicio;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.web.stream.Objetos.Enlace;
import com.web.stream.Repositorios.EnlaceRepositorio;

import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class EnlaceServicio {

    @Autowired
    public EnlaceRepositorio enlaceRepositorio;

    // Crear enlace
    public Enlace crearEnlace(Enlace enlace) {
        return enlaceRepositorio.save(enlace);
    }

    // Listar todos los enlaces
    public java.util.List<Enlace> obtenerTodos() {
        return enlaceRepositorio.findAll();
    }

    // Buscar enlace por ID
    public Enlace obtenerEnlacePorId(Long id) {
        return enlaceRepositorio.findById(id).orElse(null);
    }

    // Eliminar enlace
    public void eliminarEnlace(Long id) {
        enlaceRepositorio.deleteById(id);
    }

    // Actualizar enlace
    public Enlace actualizarEnlace(Long id, Enlace enlaceActualizado) {

        Optional<Enlace> enlaceExistente = enlaceRepositorio.findById(id);

        if (enlaceExistente.isPresent()) {

            Enlace enlace = enlaceExistente.get();

            enlace.setNombre(enlaceActualizado.getNombre());
            enlace.setUrl(enlaceActualizado.getUrl());
            enlace.setTipo(enlaceActualizado.getTipo());
            enlace.setIcono(enlaceActualizado.getIcono());
            enlace.setActivo(enlaceActualizado.getActivo());
            enlace.setPiePagina(enlaceActualizado.getPiePagina());
            return enlaceRepositorio.save(enlace);

        } else {
            return null;
        }
    }
}