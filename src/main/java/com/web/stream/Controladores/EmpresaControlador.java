package com.web.stream.Controladores;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.web.stream.Objetos.Empresa;
import com.web.stream.Servicio.EmpresaServicio;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/empresas")
@CrossOrigin(origins = "*")
public class EmpresaControlador {

    @Autowired
    private EmpresaServicio empresaServicio;

    // POST: Crear empresa
    @PostMapping
    public ResponseEntity<Empresa> crearEmpresa(@Valid @RequestBody Empresa empresa) {
        Empresa nuevaEmpresa = empresaServicio.crearEmpresa(empresa);
        return ResponseEntity.ok(nuevaEmpresa);
    }

    // GET: Listar todas las empresas
    @GetMapping
    public ResponseEntity<List<Empresa>> obtenerEmpresas() {
        return ResponseEntity.ok(empresaServicio.obtenerEmpresas());
    }

    // GET: Buscar empresa por ID
    @GetMapping("/{id}")
    public ResponseEntity<Empresa> obtenerEmpresaPorId(@PathVariable Long id) {
        Empresa empresa = empresaServicio.obtenerEmpresaPorId(id);

        if (empresa == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(empresa);
    }

    // GET: Buscar por nombre exacto
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<Empresa> obtenerEmpresaPorNombre(@PathVariable String nombre) {
        Empresa empresa = empresaServicio.obtenerEmpresaPorNombre(nombre);

        if (empresa == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(empresa);
    }

    // GET: Buscar por email
    @GetMapping("/email/{email}")
    public ResponseEntity<Empresa> obtenerEmpresaPorEmail(@PathVariable String email) {
        Empresa empresa = empresaServicio.obtenerEmpresaPorEmail(email);

        if (empresa == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(empresa);
    }

    // PUT: Actualizar empresa
    @PutMapping("/{id}")
    public ResponseEntity<Empresa> actualizarEmpresa(
            @PathVariable Long id,
            @Valid @RequestBody Empresa empresaActualizada) {

        Empresa empresa = empresaServicio.actualizarEmpresa(id, empresaActualizada);

        if (empresa == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(empresa);
    }

    // DELETE: Eliminar empresa
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpresa(@PathVariable Long id) {
        Empresa empresa = empresaServicio.obtenerEmpresaPorId(id);

        if (empresa == null) {
            return ResponseEntity.notFound().build();
        }

        empresaServicio.eliminarEmpresa(id);
        return ResponseEntity.noContent().build();
    }
}
