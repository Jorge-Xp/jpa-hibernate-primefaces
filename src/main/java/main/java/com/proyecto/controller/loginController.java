/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.proyecto.controller;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.Serializable;
import main.java.com.proyecto.entity.Usuario;
import main.java.com.proyecto.facade.UsuarioFacade;
import main.java.com.resourses.Conexion;

/**
 *
 * @author Jorge
 */
@Named("loginController")
@ViewScoped
public class loginController implements Serializable  {
    
    @Inject
    UsuarioFacade usuarioFacade;
    
    private Usuario user;
    private String usuario;
    private String pass;
    
    public void login() {
        
        try {
            user = usuarioFacade.verificarUsuario(usuario, pass);
                if (user != null) {
                    
                    HttpSession session = (HttpSession) FacesContext
                            .getCurrentInstance()
                            .getExternalContext()
                            .getSession(true);

                    session.setAttribute("usuario", user);

                    
                    FacesContext context = FacesContext.getCurrentInstance();
                    /*
                    context.getExternalContext()
                           .getSessionMap()
                           .put("usuario", user);
                    */
                    
                    FacesContext.getCurrentInstance()
                                .getExternalContext()
                                .redirect(
                                    FacesContext.getCurrentInstance()
                                        .getExternalContext()
                                        .getRequestContextPath()
                                    + "/inicio/index.xhtml"
                                );
                }else {
                    FacesContext.getCurrentInstance().addMessage( null, new FacesMessage( FacesMessage.SEVERITY_ERROR, "Usuario no encontrado", "El usuario o contraseña son incorrectos." ) ); 
                } 
            } catch (Exception e) { 
                e.printStackTrace(); FacesContext.getCurrentInstance().addMessage( null, new FacesMessage( FacesMessage.SEVERITY_ERROR, "Error", "Ocurrió un error al iniciar sesión." ) ); 
            }
    }
    
    public void cerrarSession(){
        System.out.println("se esta cerrando la session");
        
        HttpSession session = (HttpSession) FacesContext
                .getCurrentInstance()
                .getExternalContext()
                .getSession(false);

        if (session != null) {
            session.invalidate();
        }

        try {
            FacesContext.getCurrentInstance()
                    .getExternalContext()
                    .redirect("../index.xhtml");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void conectar(){
        
        System.out.println("llego al metodo");
        Conexion conexion = new Conexion();
        
        conexion.conectar();
    }

    /**
     * @return the usuario
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * @param usuario the usuario to set
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * @return the pass
     */
    public String getPass() {
        return pass;
    }

    /**
     * @param pass the pass to set
     */
    public void setPass(String pass) {
        this.pass = pass;
    }
}
