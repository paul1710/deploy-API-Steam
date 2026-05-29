package com.web.stream.Servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.web.stream.Objetos.PieDePagina;
import com.web.stream.Repositorios.PieDePaginaRepositorio;

import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class PieDePaginaServicio {

    @Autowired
    public PieDePaginaRepositorio pieDePaginaRepositorio;

    // Crear pie de página
    public PieDePagina crearPieDePagina(PieDePagina pieDePagina) {
        return pieDePaginaRepositorio.save(pieDePagina);
    }

    // Obtener pies de página activos
    public List<PieDePagina> obtenerPiePaginas() {
        return pieDePaginaRepositorio.findByActivoTrue();
    }

    // Buscar pie de página por ID
    public PieDePagina obtenerPiePaginaPorId(Long id) {
        return pieDePaginaRepositorio.findById(id).orElse(null);
    }

    // Eliminar pie de página
    public void eliminarPiePagina(Long id) {
        pieDePaginaRepositorio.deleteById(id);
    }

    // Actualizar pie de página
    public PieDePagina actualizarPiePagina(Long id, PieDePagina piePaginaActualizado) {

        Optional<PieDePagina> piePaginaExistente =
                pieDePaginaRepositorio.findById(id);

        if (piePaginaExistente.isPresent()) {

            PieDePagina piePagina = piePaginaExistente.get();

            piePagina.setTitulo(piePaginaActualizado.getTitulo());
            piePagina.setDescripcion(piePaginaActualizado.getDescripcion());
            piePagina.setLogo(piePaginaActualizado.getLogo());
            piePagina.setDireccion(piePaginaActualizado.getDireccion());
            piePagina.setTelefono(piePaginaActualizado.getTelefono());
            piePagina.setCorreo(piePaginaActualizado.getCorreo());
            piePagina.setCopyright(piePaginaActualizado.getCopyright());
            piePagina.setActivo(piePaginaActualizado.getActivo());

            return pieDePaginaRepositorio.save(piePagina);

        } else {
            return null;
        }
    }
}