package com.web.stream.Servicio;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.web.stream.Objetos.Modulo;
import com.web.stream.Repositorios.ModuloRepositorio;
import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class ModuloServicio {

    @Autowired
    public ModuloRepositorio moduloRepositorio;

    public Modulo crearModulo(Modulo modulo) {
        return moduloRepositorio.save(modulo);
    }

    // Obtener los módulos ordenados
    public List<Modulo> obtenerModulos() {
        return moduloRepositorio.findAllByOrderByOrdenAsc();
    }

    // Buscar un módulo por su ID
    public Modulo obtenerModuloPorId(Long id) {
        return moduloRepositorio.findById(id).orElse(null);
    }

    public void eliminarModulo(Long id) {
        moduloRepositorio.deleteById(id);
    }

    public Modulo actualizarModulo(Long id, Modulo moduloActualizado) {
        Optional<Modulo> moduloExistente = moduloRepositorio.findById(id);
        
        if (moduloExistente.isPresent()) {
            Modulo modulo = moduloExistente.get();
            
            modulo.setTitulo(moduloActualizado.getTitulo());
            modulo.setDescripcion(moduloActualizado.getDescripcion());
            modulo.setOrden(moduloActualizado.getOrden());
            
            return moduloRepositorio.save(modulo);
        } else {
            return null;
        }
    }
}
