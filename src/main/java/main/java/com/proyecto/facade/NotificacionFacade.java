/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.proyecto.facade;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import main.java.com.proyecto.entity.Notificacion;
import main.java.com.proyecto.entity.Usuario;
import main.java.com.resourses.JPAUtil;

/**
 *
 * @author Jorge
 */
public class NotificacionFacade extends AbstractFacade<Notificacion> implements NotificacionFacadeImpl{

    @PersistenceContext(unitName = "JPAPROYECT")
    private EntityManager em;
    
    public NotificacionFacade() {
        super(Notificacion.class);
    }

    
    
    //Notificacion de usuario a usuario
    @Override
    public void crearNotificacion(Usuario id_usuario_emisor, Usuario id_usuario_receptor, Map<String, Object> mensaje) {
        
        Notificacion notificacion = new Notificacion();
        try{
            notificacion.setId_usuario_emisor(id_usuario_emisor);
            notificacion.setId_usuario_receptor(id_usuario_receptor);
            notificacion.setTitulo((String) mensaje.get("titulo"));
            notificacion.setMensaje((String) mensaje.get("mensaje"));
            notificacion.setTipo(Notificacion.CREACION_USUARIO);
            notificacion.setFecha(LocalDateTime.MIN);
            notificacion.setLeida(Boolean.FALSE);
            
            em.getTransaction().begin();

            em.persist(notificacion);

            em.getTransaction().commit();
            
        }catch(Exception e){
            System.out.println("Error en el facadeNotificacion CrearNotificacion");
        }finally{
            em.close();
        }
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public void crearNotificacionSistema(Usuario id_usuario_receptor, Map<String, Object> mensaje) {
        
        Notificacion notificacion = new Notificacion();
        EntityManager entityManager = null; 
        try{
            
            entityManager = JPAUtil.createEntityManager();
            entityManager.getTransaction().begin();

            Usuario sistema = entityManager.find(Usuario.class, 2);
            Usuario receptorAsociado = entityManager.merge(id_usuario_receptor);
            
            //System.out.println("encontro usuario sistema " + sistema.getUsername());
            
            notificacion.setId_usuario_emisor(sistema);
            notificacion.setId_usuario_receptor(receptorAsociado);
            notificacion.setTitulo((String) mensaje.get("titulo"));
            notificacion.setMensaje((String) mensaje.get("mensaje"));
            notificacion.setTipo(Notificacion.CREACION_USUARIO);
            notificacion.setFecha(LocalDateTime.now());
            notificacion.setLeida(Boolean.FALSE);
            
            
            entityManager.persist(notificacion);

            entityManager.getTransaction().commit();
            
        }catch(Exception e){
            System.out.println("Error en el facadeNotificacion CrearNotificacionSistema");
            if (entityManager != null && entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }
            System.out.println("Error en el facadeNotificacion CrearNotificacionSistema:");
            e.printStackTrace();
        }finally{
            if (entityManager != null && entityManager.isOpen()) {
                entityManager.close();
            }
        }
    }

    @Override
    public List<Notificacion> notificacionPorIdReceptor(Long id_usuario_receptor) {
        
        List<Notificacion> respuesta = null;
        try{
            //Map<String,Object> parameters = new HashMap<>();
            
            //parameters.put("id_notificacion", 1);
            respuesta = findWithQuery(
                    "SELECT e FROM Notificacion e " +
                    "WHERE e.id_usuario_receptor.id = :id_usuario_receptor"
                    ,Map.of("id_usuario_receptor",id_usuario_receptor));
                    
        }catch(Exception e){
            System.out.println("Error en el facadeNotificacion notificacionPorId");
            e.printStackTrace();
        }
        return respuesta;
    }
    
    @Override
    public Long contarNotificacionesPorReceptor(Long id_usuario_receptor) {
         
        try {
            return countQuery(
                "SELECT COUNT(e) FROM Notificacion e WHERE e.id_usuario_receptor.id = :id_usuario_receptor",
                Map.of("id_usuario_receptor", id_usuario_receptor));
        } catch(Exception e) {
            System.out.println("Error en el facadeNotificicacion ");
            e.printStackTrace();
            return 0L;
        }
    }
    
}
