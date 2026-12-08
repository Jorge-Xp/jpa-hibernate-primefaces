/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.proyecto.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Jorge
 */
@Entity
@Table(name = "usuario")
public class Usuario implements Serializable {


    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long id;

    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "activo", nullable = false)
    private boolean activo;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<AreaPermisos> areaPermisos; 
    
    @OneToMany(mappedBy = "id_usuario_receptor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)//quedara muy saturado con eager a la larga?
    private List<Notificacion> lista_notificacion;
    
    @OneToMany(mappedBy = "usuario_creacion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Empleado> listaEmpleados; 

    public Usuario() {
    }

    public Usuario(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<Empleado> getListaEmpleado() {
        return listaEmpleados;
    }

    public void setEmpleado(Empleado empleado) {
        this.listaEmpleados = listaEmpleados;
    }
    
    /**
     * @return the areaPermisos
     */
    public List<AreaPermisos> getAreaPermisos() {
        return areaPermisos;
    }

    /**
     * @param areaPermisos the areaPermisos to set
     */
    public void setAreaPermisos(List<AreaPermisos> areaPermisos) {
        this.areaPermisos = areaPermisos;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Usuario)) {
            return false;
        }
        Usuario other = (Usuario) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "Usuario[id=" + id + ", username=" + username + "]";
    }

    /**
     * @return the id_totificacion
     */
    public List<Notificacion> getLista_ntotificacion() {
        return lista_notificacion;
    }

    /**
     * @param id_totificacion the id_totificacion to set
     */
    public void setLista_notificacion(List<Notificacion> lista_notificacion) {
        this.lista_notificacion = lista_notificacion;
    }
}
