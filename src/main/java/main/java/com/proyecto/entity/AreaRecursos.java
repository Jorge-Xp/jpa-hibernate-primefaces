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
@Table(name = "areaRecursos")
public class AreaRecursos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_area_recursos")
    private Integer id_area_recursos;
    
    @Column(name = "nombre_area")
    private String nombre_area;
    
    @Column(name = "ruta")
    private String ruta;
    
    @ManyToOne
    @JoinColumn(name = "id_area_permisos")
    private AreaPermisos id_area_permisos;
    
    
    @OneToMany(mappedBy = "PKPermisosId", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<PermisosRecursos> permisos_recursos; 
    
    public AreaRecursos(){
        
    }


    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id_area_recursos != null ? id_area_recursos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AreaRecursos)) {
            return false;
        }
        AreaRecursos other = (AreaRecursos) object;
        if ((this.id_area_recursos == null && other.id_area_recursos != null) || (this.id_area_recursos != null && !this.id_area_recursos.equals(other.id_area_recursos))) {
            return false;
        }
        return true;
    }
    
    public Integer d_area_recursos() {
        return id_area_recursos;
    }

    public void setId_area_recursos(Integer id_area_recursos) {
        this.id_area_recursos = id_area_recursos;
    }

    @Override
    public String toString() {
        return "main.java.com.proyecto.entity.AreaRecursos[ id=" + id_area_recursos + " ]";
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

    /**
     * @return the id_area_permisos
     */
    public AreaPermisos getId_area_permisos() {
        return id_area_permisos;
    }

    /**
     * @param id_area_permisos the id_area_permisos to set
     */
    public void setId_area_permisos(AreaPermisos id_area_permisos) {
        this.id_area_permisos = id_area_permisos;
    }

    
    public List<PermisosRecursos> getPermisos_recursos() {
        return permisos_recursos;
    }

    
    public void setPermisos_recursos(List<PermisosRecursos> permisos_recursos) {
        this.permisos_recursos = permisos_recursos;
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
    
    
}
