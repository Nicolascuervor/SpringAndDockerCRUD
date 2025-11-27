package co.cue.crudestudiantesspringydocker.service;

import co.cue.crudestudiantesspringydocker.models.entities.Estudiante;
import co.cue.crudestudiantesspringydocker.repository.EstudianteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {
    private final EstudianteRepository estudianteRepository;

    // Inyección de dependencias por constructor
    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    // LISTAR
    public List<Estudiante> findAll() {
        return estudianteRepository.findAll();
    }

    // BUSCAR POR ID
    public Optional<Estudiante> findById(Long id) {
        return estudianteRepository.findById(id);
    }

    // GUARDAR
    public Estudiante save(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    // ACTUALIZAR
    public Estudiante update(Long id, Estudiante estudianteActualizado) {
        return estudianteRepository.findById(id)
                .map(estudianteExistente -> {
                    estudianteExistente.setNombre(estudianteActualizado.getNombre());
                    estudianteExistente.setApellido(estudianteActualizado.getApellido());
                    estudianteExistente.setEmail(estudianteActualizado.getEmail());
                    estudianteExistente.setSemestre(estudianteActualizado.getSemestre());
                    return estudianteRepository.save(estudianteExistente);
                })
                // CAMBIO AQUÍ TAMBIÉN
                .orElseThrow(() -> new EntityNotFoundException("Estudiante no encontrado con ID: " + id));
    }

    // ELIMINAR
    public void deleteById(Long id) {
        if (!estudianteRepository.existsById(id)) {
            // CAMBIO AQUÍ: Usamos una excepción específica para entidades no encontradas
            throw new EntityNotFoundException("No se puede eliminar: Estudiante no encontrado con ID " + id);
        }
        estudianteRepository.deleteById(id);
    }
}
