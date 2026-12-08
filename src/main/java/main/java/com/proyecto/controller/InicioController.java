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
import main.java.com.proyecto.entity.AreaPermisos;
import main.java.com.proyecto.entity.AreaRecursos;
import main.java.com.proyecto.entity.Notificacion;
import main.java.com.proyecto.entity.Usuario;
import main.java.com.proyecto.facade.NotificacionFacade;
import org.primefaces.model.menu.DefaultMenuItem;
import org.primefaces.model.menu.DefaultMenuModel;
import org.primefaces.model.menu.DefaultSubMenu;
import org.primefaces.model.menu.MenuModel;

/**
 *
 * @author Jorge
 */
@Named("inicioController")
@ViewScoped
public class InicioController implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @Inject
    NotificacionFacade notificacionFacade;

    private HttpSession session;
    private Usuario usuarioSession;
    private String nombreUsuario ;
    //private List<Notificacion> lista_de_notificaciones;
    
    private MenuModel model;
    
    

    @PostConstruct
    public void init() {

         try {
            
            session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
            nombreUsuario = this.traerNombreUsuario();

            List<AreaPermisos> permisos = usuarioSession.getAreaPermisos();// validar mejor los permisos -- al final si tocara con una consulta para validar los permisos y dejarlo en lazy

            getContadorNotificaciones();
            //lista_de_notificaciones = notificacionFacade.notificacionPorIdReceptor(usuarioSession.getId());// desperdicio de recursos
            
            //usuarioSession.setLista_notificacion(lista_de_notificaciones);
                    
            // 1. Instanciar el modelo principal
            model = new DefaultMenuModel();
            
            for(AreaPermisos p : permisos){
                
                DefaultSubMenu menu = DefaultSubMenu.builder()
                    .label(p.getNombre_area())
                    .icon(p.getIcono())
                    .build();
                
                System.out.println(p.getNombre_area());

                model.getElements().add(menu);
                
                for(AreaRecursos r : p.getArea_recursos()){
                    
                    System.out.println(r.getNombre_area());
                    
                    DefaultMenuItem item = DefaultMenuItem.builder()
                    .value(r.getNombre_area())
                    .outcome(r.getRuta()) // Navegación de JSF
                    .build();
                
                menu.getElements().add(item);
                
                }
                
            }


            
        } catch (Exception e) {
            System.out.println("❌ ERROR CRÍTICO EN EL INIT: " + e.getMessage());
            e.printStackTrace(); 
        }
        
        
         //System.out.println("nombreUsuario " + nombreUsuario + "--------");
    }

    public String traerNombreUsuario() {

        String respuesta = "";
        if (session != null) {

            Object usuario = session.getAttribute("usuario");

            if (usuario != null) {
                usuarioSession = ((main.java.com.proyecto.entity.Usuario) usuario);
                respuesta = usuarioSession.getUsername();
            }
        }

        return respuesta;
    }
    
    

    public Long getContadorNotificaciones(){
        
        Long resultado = 0L;
        
        try{
            /*
            lista_de_notificaciones = notificacionFacade.notificacionPorIdReceptor(usuarioSession.getId());
            usuarioSession.setLista_notificacion(lista_de_notificaciones);//
            resultado = usuarioSession.getLista_ntotificacion().size();//hacer la busqueda para actualizar y quitar el eager o actualizar el usuario de session?
            System.out.println("esta recontando " + usuarioSession.getLista_ntotificacion().size());
            */
            
            resultado = this.notificacionFacade.contarNotificacionesPorReceptor(usuarioSession.getId());
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return resultado;
    }
    /**
     * @return the model
     */
    public MenuModel getModel() {
        return model;
    }

    /**
     * @return the nombreUsuario
     */
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    /**
     * @param nombreUsuario the nombreUsuario to set
     */
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    
    /**
     * @return the usuario
     */
    public Usuario getUsuarioSession() {
        return usuarioSession;
    }

    /**
     * @param usuario the usuario to set
     */
    public void setUsuario(Usuario usuario) {
        this.usuarioSession = usuarioSession;
    }
    
}
