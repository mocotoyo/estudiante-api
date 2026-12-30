package bo.edu.examen;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "estudiante")
public class Estudiante extends PanacheEntity {

    public String nombres;
    public String apellidos;
    public String ci;
    public String correo;
    public String carrera;
    public Integer semestre;

}