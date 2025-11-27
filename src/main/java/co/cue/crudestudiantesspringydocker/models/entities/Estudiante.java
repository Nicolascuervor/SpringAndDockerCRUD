package co.cue.crudestudiantesspringydocker.models.entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity                   // Marca la clase como Entidad JPA
@Table(name = "estudiantes") // Define el nombre de la tabla en BD
@Data                     // Genera Getters, Setters, toString, equals y hashCode
@NoArgsConstructor        // Constructor vacío (Requerido por JPA)
@AllArgsConstructor       // Constructor completo (Requerido por Builder)
@Builder                  // Implementa patrón Builder para creación fluida de objetos
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID Auto-incrementable (MySQL)
    private Long id;

    @Column(nullable = false, length = 100) // Obligatorio, Máx 100 chars
    private String nombre;

    @Column(nullable = false, length = 100) // Obligatorio, Máx 100 chars
    private String apellido;

    @Column(nullable = false, length = 150, unique = true) // Obligatorio, Único (No duplicados)
    private String email;

    @Column(nullable = false) // Obligatorio
    private Integer semestre;
}
