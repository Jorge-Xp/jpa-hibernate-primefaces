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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Jorge
 */
@Entity
@Table(name = "areaPermisos")
public class AreaPermisos implements Serializable {


    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PK_permiso_id")
    private Long pk_permiso_id;

    @Column(name = "nombre_area", nullable = false, unique = true, length = 20)
    private String nombre_area;
    
    @ManyToOne
    @JoinColumn(name = "usuario_permisos_id")
    private Usuario usuario;
    
    @Column(name = "icono", nullable = false, unique = true, length = 20)
    private String icono;
    
    @Column(name = "ruta", nullable = false, unique = true, length = 100)
    private String ruta;
    
    @OneToMany(mappedBy = "id_area_permisos", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<AreaRecursos> area_recursos; 
    
    public AreaPermisos(Long pk_permiso_id, String nombre_area, Usuario usuario_permisos_id) {
        this.pk_permiso_id = pk_permiso_id;
        this.nombre_area = nombre_area;
    }

    public AreaPermisos() {
    }

    

    /**
     * @return the pk_permiso_id
     */
    public Long getPk_permiso_id() {
        return pk_permiso_id;
    }

    /**
     * @param pk_permiso_id the pk_permiso_id to set
     */
    public void setPk_permiso_id(Long pk_permiso_id) {
        this.pk_permiso_id = pk_permiso_id;
    }

    /**
     * @return the nombre_area
     */
    public String getNombre_area() {
        return nombre_area;
    }

    /**
     * @param nombre_area the nombre_area to set
     */
    public void setNombre_area(String nombre_area) {
        this.nombre_area = nombre_area;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pk_permiso_id != null ? pk_permiso_id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Usuario)) {
            return false;
        }
        AreaPermisos other = (AreaPermisos) object;
        return !((this.pk_permiso_id == null && other.pk_permiso_id != null) || (this.pk_permiso_id != null && !this.pk_permiso_id.equals(other.pk_permiso_id)));
    }

    @Override
    public String toString() {
        return "AreaPermisos{" + "pk_permiso_id=" + pk_permiso_id + ", nombre_area=" + nombre_area + '}';
    }

    /**
     * @return the usuario
     */
    public Usuario getUsuario() {
        return usuario;
    }

    /**
     * @param usuario the usuario to set
     */
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    /**
     * @return the icono
     */
    public String getIcono() {
        return icono;
    }

    /**
     * @param icono the icono to set
     */
    public void setIcono(String icono) {
        this.icono = icono;
    }

    /**
     * @return the ruta
     */
    public String getRuta() {
        return ruta;
    }

    /**
     * @param ruta the ruta to set
     */
    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    /**
     * @return the area_recursos
     */
    public List<AreaRecursos> getArea_recursos() {
        return area_recursos;
    }

    /**
     * @param area_recursos the area_recursos to set
     */
    public void setArea_recursos(List<AreaRecursos> area_recursos) {
        this.area_recursos = area_recursos;
    }
    
}
