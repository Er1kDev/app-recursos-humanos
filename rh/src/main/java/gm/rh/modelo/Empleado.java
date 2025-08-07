package gm.rh.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity // Para crear de manera automatica la tabla en la base de datos
@Data // Se generan los metodos get y set de manera automatica
@NoArgsConstructor // Constructor sin Argumentos
@AllArgsConstructor // Constructor con todos los argumentos, con todos los atributos de nuestra clase
@ToString // Para que se mande imprimir la información de este objeto de tipo empleado en caso de ser necesario
public class Empleado {
    @Id // Llave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Llave primaria autoincrementable
    Integer idEmpleado;
    String nombre;
    String departamento;
    Double sueldo;
}
