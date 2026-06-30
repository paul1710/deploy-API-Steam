package com.web.stream.Servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.web.stream.Objetos.Curso;
import com.web.stream.Repositorios.CursoRepositorio;

import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class CursoServicio {

    @Autowired
    private CursoRepositorio cursoRepositorio; // Inyección privada por seguridad

    public Curso crearCurso(Curso curso) {
        return cursoRepositorio.save(curso);
    }

    public List<Curso> obtenerCursos() {
        return cursoRepositorio.findAll();
    }

    public Curso obtenerCursoPorId(Long id) {
        return cursoRepositorio.findById(id).orElse(null);
    }

    public Curso obtenerCursoPorTitulo(String titulo) {
        return cursoRepositorio.findByTitulo(titulo);
    }

    public Curso obtenerCursoPorCodigo(String codigo) {
        return cursoRepositorio.findByCodigo(codigo);
    }

    // Cursos que pertenecen a una empresa (unidad educativa) específica
    public List<Curso> obtenerCursosPorEmpresa(Long empresaId) {
        return cursoRepositorio.findByEmpresaId(empresaId);
    }

    public void eliminarCurso(Long id) {
        cursoRepositorio.deleteById(id);
    }

    public Curso actualizarCurso(Long id, Curso cursoActualizado) {
        Optional<Curso> cursoExistente = cursoRepositorio.findById(id);
        if (cursoExistente.isPresent()) {
            Curso curso = cursoExistente.get();

            // Actualizamos solo los atributos de la versión "vitrina"
            curso.setTitulo(cursoActualizado.getTitulo());
            curso.setCodigo(cursoActualizado.getCodigo());
            curso.setDescripcion(cursoActualizado.getDescripcion());
            curso.setInformacionActividades(cursoActualizado.getInformacionActividades());
            curso.setModalidad(cursoActualizado.getModalidad());
            curso.setCategoria(cursoActualizado.getCategoria());
            curso.setEmpresa(cursoActualizado.getEmpresa());

            return cursoRepositorio.save(curso);
        } else {
            return null;
        }
    }
}