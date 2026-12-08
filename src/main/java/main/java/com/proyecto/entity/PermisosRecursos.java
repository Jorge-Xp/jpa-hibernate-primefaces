/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.proyecto.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 *
 * @author Jorge
 */
@Entity
@Table(name = "permisosRecursos")
public class PermisosRecursos implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PK_permisos_id")
    private Integer PKPermisosId;
    
    @Column(name = "crear")
    private boolean crear;
    
    @Column(name = "modificar")
    private boolean modificar;
    
    @Column(name = "leer")
    private boolean leer;
    
    @Column(name = "eliminar")
    private boolean eliminar;

    public PermisosRecursos() {
    }

    public PermisosRecursos(boolean crear, boolean modificar, boolean leer, boolean eliminar) {
        this.crear = crear;
        this.modificar = modificar;
        this.leer = leer;
        this.eliminar = eliminar;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (PKPermisosId != null ? PKPermisosId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof PermisosRecursos)) {
            return false;
        }
        PermisosRecursos other = (PermisosRecursos) object;
        return !((this.PKPermisosId == null && other.PKPermisosId != null) || (this.PKPermisosId != null && !this.PKPermisosId.equals(other.PKPermisosId)));
    }
    
    
    /**
     * @return the PKPermisosId
     */
    public Integer getPKPermisosId() {
        return PKPermisosId;
    }

    /**
     * @param PKPermisosId the PKPermisosId to set
     */
    public void setPKPermisosId(Integer PKPermisosId) {
        this.PKPermisosId = PKPermisosId;
    }

    /**
     * @return the crear
     */
    public boolean isCrear() {
        return crear;
    }

    /**
     * @param crear the crear to set
     */
    public void setCrear(boolean crear) {
        this.crear = crear;
    }

    /**
     * @return the modificar
     */
    public boolean isModificar() {
        return modificar;
    }

    /**
     * @param modificar the modificar to set
     */
    public void setModificar(boolean modificar) {
        this.modificar = modificar;
    }

    /**
     * @return the leer
     */
    public boolean isLeer() {
        return leer;
    }

    /**
     * @param leer the leer to set
     */
    public void setLeer(boolean leer) {
        this.leer = leer;
    }

    /**
     * @return the eliminar
     */
    public boolean isEliminar() {
        return eliminar;
    }

    /**
     * @param eliminar the eliminar to set
     */
    public void setEliminar(boolean eliminar) {
        this.eliminar = eliminar;
    }

    @Override
    public String toString() {
        return "PermisosRecursos{" + "PKPermisosId=" + PKPermisosId + ", crear=" + crear + ", modificar=" + modificar + ", leer=" + leer + ", eliminar=" + eliminar + '}';
    }
    
    
}
