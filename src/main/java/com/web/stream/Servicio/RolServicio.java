package com.web.stream.Servicio;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.web.stream.Objetos.Rol;
import com.web.stream.Repositorios.RolRepositorio;
import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class RolServicio {
    
    @Autowired
    public RolRepositorio rolRepositorio;

    public Rol crearRol(Rol rol){
        return rolRepositorio.save(rol);
    }

    public List<Rol> obtenerRoles(){
        return rolRepositorio.findAll();
    }

    public Rol obtenerRolPorId(Long id){
        return rolRepositorio.findById(id).orElse(null);
    }

    public Rol obtenerRolPorNombre(String nombre){
        return rolRepositorio.findByNombre(nombre);
    }

    public void eliminarRol(Long id){
        rolRepositorio.deleteById(id);
    }

    public Rol actualizarRol(Long id, Rol rolActualizado){
        Optional<Rol> rolExistente = rolRepositorio.findById(id);
        if (rolExistente.isPresent()){
            Rol rol = rolExistente.get();
            rol.setNombre(rolActualizado.getNombre());
            rol.setDescripcion(rolActualizado.getDescripcion());
            return rolRepositorio.save(rol);
        } else {
            return null;
        }
    }
}
