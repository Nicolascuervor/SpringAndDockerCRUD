package co.cue.crudestudiantesspringydocker.repository;

import co.cue.crudestudiantesspringydocker.models.entities.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Marca la interfaz como un componente de acceso a datos (DAO)
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    // Al extender JpaRepository, obtenemos automáticamente:
    // 1. Métodos CRUD estándar (save, findById, delete, etc.)
}
