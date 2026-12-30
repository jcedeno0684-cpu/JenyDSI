package com.utm.refugio_backend.controller;

import com.utm.refugio_backend.model.Rescate;
import com.utm.refugio_backend.repository.RescateRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST que expone los endpoints CRUD para gestionar rescates animales.
 */
@RestController
@RequestMapping("/api/rescates")
@CrossOrigin(origins = "*")
public class RescateController {

    private final RescateRepository rescateRepository;

    // Inyección de dependencias por constructor
    public RescateController(RescateRepository rescateRepository) {
        this.rescateRepository = rescateRepository;
    }

    // GET /api/rescates -> lista todos los rescates
    @GetMapping
    public List<Rescate> listarTodos() {
        return rescateRepository.findAll();
    }

    // GET /api/rescates/{id} -> obtiene un rescate por ID (404 si no existe)
    @GetMapping("/{id}")
    public ResponseEntity<Rescate> obtenerPorId(@PathVariable Long id) {
        return rescateRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /api/rescates -> crea un nuevo rescate y devuelve 201 Created
    @PostMapping
    public ResponseEntity<Rescate> crear(@Valid @RequestBody Rescate rescate) {
        rescate.setId(null); // Asegura inserción como nuevo registro
        Rescate guardado = rescateRepository.save(rescate);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    // PUT /api/rescates/{id} -> actualiza datos o estado de un rescate (404 si no existe)
    @PutMapping("/{id}")
    public ResponseEntity<Rescate> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Rescate datosActualizados) {

        return rescateRepository.findById(id)
                .map(existente -> {
                    existente.setTitulo(datosActualizados.getTitulo());
                    existente.setDescripcion(datosActualizados.getDescripcion());
                    existente.setCategoria(datosActualizados.getCategoria());
                    existente.setUrgencia(datosActualizados.getUrgencia());
                    existente.setEstado(datosActualizados.getEstado());
                    Rescate actualizado = rescateRepository.save(existente);
                    return ResponseEntity.ok(actualizado);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE /api/rescates/{id} -> elimina un rescate (204 No Content o 404 si no existe)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!rescateRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        rescateRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
