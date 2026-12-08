/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.proyecto.facade;

import java.util.List;
import main.java.com.proyecto.entity.Empleado;

/**
 *
 * @author Jorge
 */
public interface EmpleadoFacadeImpl {
    
    public void crear(Empleado empleado);
    
    public void actualizar(Empleado empleado);
    
    public Empleado leerPorId(Empleado empleado);
    
    public void eliminar(Long id);
    
    public List<Empleado> traerListaEmpleados();
    
    public Empleado crearEmpleado(Empleado empleado);
    
}
