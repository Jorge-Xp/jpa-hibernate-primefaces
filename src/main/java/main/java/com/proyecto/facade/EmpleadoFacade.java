/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.proyecto.facade;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import main.java.com.proyecto.entity.Empleado;

/**
 *
 * @author Jorge
 */
@ApplicationScoped //remplazo de stateless en esta version de tomcat
public class EmpleadoFacade extends AbstractFacade<Empleado> implements EmpleadoFacadeImpl {

    @PersistenceContext(unitName = "JPAPROYECT")
    private EntityManager em;
    
    public EmpleadoFacade() {
        super(Empleado.class);
    }

    @Override
    public void crear(Empleado empleado) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void actualizar(Empleado empleado) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Empleado leerPorId(Empleado empleado) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void eliminar(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<Empleado> traerListaEmpleados(){// esto es redundante..
        
        List<Empleado> lista = new ArrayList<Empleado>();
                
        try{
            
            lista = findAll();
            
        }catch(Exception e){
            System.out.println("Error al traer la lista de empleados");
        }
        
        return lista;
    }
    
    @Override
    public Empleado crearEmpleado(Empleado empleado){
        
        try{
            empleado.setFechaIngreso(LocalDateTime.now());
            this.create(empleado);
        }catch(Exception e){
            System.out.println("Error al crear el empleado");
        }
        
        
        return empleado;
    }
}
