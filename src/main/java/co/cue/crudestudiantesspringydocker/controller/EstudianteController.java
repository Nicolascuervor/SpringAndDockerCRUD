package co.cue.crudestudiantesspringydocker.controller;

import co.cue.crudestudiantesspringydocker.models.entities.Estudiante;
import co.cue.crudestudiantesspringydocker.service.EstudianteService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController // Define la clase como un controlador REST (Retorna JSON, no vistas HTML)
@RequestMapping("/api/estudiantes") // Ruta base para todos los endpoints de este controlador
public class EstudianteController {

    private final EstudianteService estudianteService;

    // Inyección de Dependencias por Constructor (Mejor práctica que @Autowired)
    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping // Maneja solicitudes HTTP GET para listar
    public List<Estudiante> getAllEstudiantes() {
        return estudianteService.findAll();
    }

    @GetMapping("/{id}") // Maneja GET con parámetro dinámico en la URL
    public ResponseEntity<Estudiante> getEstudianteById(@PathVariable Long id) { // @PathVariable: Extrae el ID de la URL
        return estudianteService.findById(id)
                .map(ResponseEntity::ok) // Retorna 200 OK con el objeto
                .orElse(ResponseEntity.notFound().build());       // Retorna 404 Not Found si no existe
    }

    @PostMapping // Maneja HTTP POST para creación
    public ResponseEntity<Estudiante> createEstudiante(@RequestBody Estudiante estudiante) { // @RequestBody: Convierte JSON a Objeto Java
        Estudiante nuevoEstudiante = estudianteService.save(estudiante);
        return new ResponseEntity<>(nuevoEstudiante, HttpStatus.CREATED); // Retorna 201 Created (Estándar para recursos nuevos)
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> updateEstudiante(@PathVariable Long id, @RequestBody Estudiante estudiante) {
        try {
            Estudiante actualizado = estudianteService.update(id, estudiante);
            return ResponseEntity.ok(actualizado);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEstudiante(@PathVariable Long id) {
        try {
            estudianteService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
