/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.proyecto.controller;

import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpSession;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import main.java.com.proyecto.entity.Empleado;
import main.java.com.proyecto.entity.Usuario;
import main.java.com.proyecto.facade.EmpleadoFacade;
import main.java.com.proyecto.facade.NotificacionFacade;
import org.primefaces.PrimeFaces;

/**
 *
 * @author Jorge
 */
@Named("empleadosController")
@ViewScoped
public class EmpleadosController implements Serializable{

    @Inject
    EmpleadoFacade empleadoFacade;
    @Inject
    NotificacionFacade notificacionFacade;
    
    private List<Empleado> listaEmpleados;
    private Empleado empleadoSeleccionado;
    private Empleado empleadoNuevo;
    private HttpSession session;
    
    @PostConstruct
    public void init(){
        
        session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
        try{
            
            listaEmpleados = empleadoFacade.traerListaEmpleados();
            
        }catch(Exception e){
            System.out.println("error en el init de empleados");
        }
            
    }

    public void prepararNuevo() {
        this.empleadoNuevo = new Empleado();
    }
    
    public String gestionarSeleccionado() {
        if (empleadoSeleccionado != null) {
            
            return "gestion_permisos.xhtml?faces-redirect=true";
        }
        return null;
    }
    
    public void guardarEmpleado(){
        
        Map<String,Object> mensaje = new HashMap<>();
        try{
            
            empleadoNuevo.setUsuarioCreacion((Usuario)session.getAttribute("usuario"));
            Empleado creado = this.empleadoFacade.crearEmpleado(empleadoNuevo);// este empleado sera al que se le mande por correo electronico ya que no es usuario
            
            mensaje.put("titulo","Se ha creado un empleado");
            mensaje.put("mensaje","Buen dia, has creado un empleado y el sistema te esta informando");
        
            notificacionFacade.crearNotificacionSistema((Usuario)session.getAttribute("usuario"),mensaje);
            
            //actulizar la lista de empleados
            listaEmpleados = empleadoFacade.traerListaEmpleados();
            //actulizar conteo mensajes
            InicioController inicio = (InicioController) FacesContext.getCurrentInstance().getApplication()
                                       .evaluateExpressionGet(FacesContext.getCurrentInstance(), "#{inicioController}", InicioController.class);
            inicio.getContadorNotificaciones();
            PrimeFaces.current().ajax().update(":formHeader");
            
        }catch(Exception e){
            System.out.println("Error en el controlador GuardarEmpleado");
        }
        
        //enviar notificacion y enviar correo
    }
            
    /**
     * @return the listaEmpleados
     */
    public List<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    /**
     * @param listaEmpleados the listaEmpleados to set
     */
    public void setListaEmpleados(List<Empleado> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }

    /**
     * @return the empleadoSeleccionado
     */
    public Empleado getEmpleadoSeleccionado() {
        return empleadoSeleccionado;
    }

    /**
     * @param empleadoSeleccionado the empleadoSeleccionado to set
     */
    public void setEmpleadoSeleccionado(Empleado empleadoSeleccionado) {
        this.empleadoSeleccionado = empleadoSeleccionado;
    }

    /**
     * @return the empleadoNuevo
     */
    public Empleado getEmpleadoNuevo() {
        return empleadoNuevo;
    }

    /**
     * @param empleadoNuevo the empleadoNuevo to set
     */
    public void setEmpleadoNuevo(Empleado empleadoNuevo) {
        this.empleadoNuevo = empleadoNuevo;
    }

    
}
