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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDateTime;

/*
    [id_notificacion] [int] IDENTITY(1,1) NOT NULL,
[id_usuario_emisor] [bigint] NULL,
[id_usuario_receptor] [bigint] NOT NULL,
[titulo] [varchar](100) NOT NULL,
[mensaje] [varchar](800) NOT NULL,
[tipo] [int] NOT NULL,
[fecha] [datetime] NOT NULL,
[leida] [bit] NOT NULL,
*/

/**
 *
 * @author Jorge
 */
@Entity
@Table(name = "notificacion")
public class Notificacion implements Serializable {

    public static int CREACION_USUARIO = 1;
    

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_notificacion")
    private Integer id_notificacion;

    @ManyToOne
    @JoinColumn(name = "id_usuario_emisor")
    private Usuario id_usuario_emisor;
   
    @ManyToOne
    @JoinColumn(name = "id_usuario_receptor")
    private Usuario id_usuario_receptor;
   
    @Column(name = "titulo", nullable = false, length = 100)
    private String titulo;
   
    @Column(name = "mensaje", nullable = false, length = 800)
    private String mensaje;
   
    @Column(name = "tipo", nullable = false)
    private Integer tipo;
   
    //@Temporal(TemporalType.TIMESTAMP) java -8
    @Column(name = "fecha")
    private LocalDateTime fecha;
   
    @Column(name = "leida", nullable = false, length = 50)
    private Boolean leida;

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id_notificacion != null ? id_notificacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Notificacion)) {
            return false;
        }
        Notificacion other = (Notificacion) object;
        if ((this.id_notificacion == null && other.id_notificacion != null) || (this.id_notificacion != null && !this.id_notificacion.equals(other.id_notificacion))) {
            return false;
        }
        return true;
    }
    
    /**
     * @return the id_notificacion
     */
    public Integer getId_notificacion() {
        return id_notificacion;
    }

    /**
     * @param id_notificacion the id_notificacion to set
     */
    public void setId_notificacion(Integer id_notificacion) {
        this.id_notificacion = id_notificacion;
    }

    /**
     * @return the id_usuario_emisor
     */
    public Usuario getId_usuario_emisor() {
        return id_usuario_emisor;
    }

    /**
     * @param id_usuario_emisor the id_usuario_emisor to set
     */
    public void setId_usuario_emisor(Usuario id_usuario_emisor) {
        this.id_usuario_emisor = id_usuario_emisor;
    }

    /**
     * @return the id_usuario_receptor
     */
    public Usuario getId_usuario_receptor() {
        return id_usuario_receptor;
    }

    /**
     * @param id_usuario_receptor the id_usuario_receptor to set
     */
    public void setId_usuario_receptor(Usuario id_usuario_receptor) {
        this.id_usuario_receptor = id_usuario_receptor;
    }

    /**
     * @return the titulo
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * @param titulo the titulo to set
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * @return the mensaje
     */
    public String getMensaje() {
        return mensaje;
    }

    /**
     * @param mensaje the mensaje to set
     */
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    /**
     * @return the tipo
     */
    public Integer getTipo() {
        return tipo;
    }

    /**
     * @param tipo the tipo to set
     */
    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    /**
     * @return the fecha
     */
    public LocalDateTime getFecha() {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    /**
     * @return the leida
     */
    public Boolean getLeida() {
        return leida;
    }

    /**
     * @param leida the leida to set
     */
    public void setLeida(Boolean leida) {
        this.leida = leida;
    }
}
