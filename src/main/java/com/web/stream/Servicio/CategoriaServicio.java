package com.web.stream.Servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.web.stream.Objetos.Categoria;
import com.web.stream.Repositorios.CategoriaRepositorio;

import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class CategoriaServicio {
    
    @Autowired
    private CategoriaRepositorio categoriaRepositorio; 

    public Categoria crearCategoria(Categoria categoria) {
        return categoriaRepositorio.save(categoria);
    }

    public List<Categoria> obtenerCategorias() {
        return categoriaRepositorio.findAll();
    }

    public Categoria obtenerCategoriaPorId(Long id) {
        return categoriaRepositorio.findById(id).orElse(null);
    }

    public Categoria obtenerCategoriaPorNombre(String nombre) {
        return categoriaRepositorio.findByNombre(nombre);
    }

    public void eliminarCategoria(Long id) {
        categoriaRepositorio.deleteById(id);
    }

    public Categoria actualizarCategoria(Long id, Categoria categoriaActualizada) {
        Optional<Categoria> categoriaExistente = categoriaRepositorio.findById(id);
        if (categoriaExistente.isPresent()) {
            Categoria categoria = categoriaExistente.get();
            categoria.setNombre(categoriaActualizada.getNombre());
            categoria.setDescripcion(categoriaActualizada.getDescripcion());
            
            // NUEVO: Actualizamos la URL de la imagen
            categoria.setImagenUrl(categoriaActualizada.getImagenUrl());
            
            return categoriaRepositorio.save(categoria);
        } else {
            return null;
        }
    }
}