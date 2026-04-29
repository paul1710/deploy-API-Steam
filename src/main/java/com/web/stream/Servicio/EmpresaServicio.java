package com.web.stream.Servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.web.stream.Objetos.Empresa;
import com.web.stream.Repositorios.EmpresaRepositorio;

import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class EmpresaServicio {
    @Autowired
    public EmpresaRepositorio empresaRepositorio;
    
    public Empresa crearEmpresa(Empresa empresa){
        return empresaRepositorio.save(empresa);
    }
    public List<Empresa> obtenerEmpresas(){
        return empresaRepositorio.findAll();
    }
    public Empresa obtenerEmpresaPorId(Long id){
        return empresaRepositorio.findById(id).orElse(null);
    }
    public Empresa obtenerEmpresaPorNombre(String nombre){
        return empresaRepositorio.findByNombre(nombre);
    }
    public Empresa obtenerEmpresaPorEmail(String email){
        return empresaRepositorio.findByEmail(email);
    }
    public void eliminarEmpresa(Long id){
        empresaRepositorio.deleteById(id);
    }
    public Empresa actualizarEmpresa(Long id, Empresa empresaActualizada){
        Optional<Empresa> empresaExistente = empresaRepositorio.findById(id);
        if (empresaExistente.isPresent()){
            Empresa empresa = empresaExistente.get();
            empresa.setNombre(empresaActualizada.getNombre());
            empresa.setDireccion(empresaActualizada.getDireccion());
            empresa.setTelefono(empresaActualizada.getTelefono());
            empresa.setVision(empresaActualizada.getVision());
            empresa.setMision(empresaActualizada.getMision());
            empresa.setDescripcion(empresaActualizada.getDescripcion());
            empresa.setLogoUrl(empresaActualizada.getLogoUrl());
            empresa.setEmail(empresaActualizada.getEmail());
            return empresaRepositorio.save(empresa);
        } else {
            return null;
        }
    }  
}
