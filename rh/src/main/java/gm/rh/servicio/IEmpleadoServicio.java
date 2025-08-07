package gm.rh.servicio;

import gm.rh.modelo.Empleado;

import java.util.List;

public interface IEmpleadoServicio  {
    // Listar todos los objetos de tipo empleado
    public List<Empleado> listarEmpleados();
    // Buscar los empleados por Id
    public Empleado buscarEmpleadoPorId(Integer idEmpleado);
    // Insertar y actualizar
    public Empleado guardarEmpleado(Empleado empleado);
    // Eliminar
    public void eliminarEmpleado(Empleado empleado);
}
