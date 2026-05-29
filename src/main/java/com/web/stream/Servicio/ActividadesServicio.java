package com.web.stream.Servicio;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.web.stream.Objetos.Actividades;
import com.web.stream.Repositorios.ActividadesRepositorio;
import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class ActividadesServicio {

    @Autowired
    public ActividadesRepositorio actividadesRepositorio;

    public Actividades crearActividad(Actividades actividad) {
        return actividadesRepositorio.save(actividad);
    }

    public List<Actividades> obtenerActividades() {
        return actividadesRepositorio.findAll();
    }

    public Actividades obtenerActividadPorId(Long id) {
        return actividadesRepositorio.findById(id).orElse(null);
    }

    public void eliminarActividad(Long id) {
        actividadesRepositorio.deleteById(id);
    }

    public Actividades actualizarActividad(Long id, Actividades actividadActualizada) {
        Optional<Actividades> actividadExistente = actividadesRepositorio.findById(id);
        
        if (actividadExistente.isPresent()) {
            Actividades actividad = actividadExistente.get();

            actividad.setNombre(actividadActualizada.getNombre());
            actividad.setDescripcion(actividadActualizada.getDescripcion());
            actividad.setMaterialUrl(actividadActualizada.getMaterialUrl()); 
            actividad.setModulo(actividadActualizada.getModulo());         
            return actividadesRepositorio.save(actividad);
        } else {
            return null;
        }
    }
}