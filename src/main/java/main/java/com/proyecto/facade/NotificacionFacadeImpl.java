/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.proyecto.facade;

import java.util.List;
import java.util.Map;
import main.java.com.proyecto.entity.Notificacion;
import main.java.com.proyecto.entity.Usuario;

/**
 *
 * @author Jorge
 */
public interface NotificacionFacadeImpl {
    
    public void crearNotificacion(Usuario id_usuario_emisor, Usuario id_usuario_receptor, Map<String, Object> mensaje );
    
    public void crearNotificacionSistema(Usuario id_usuario_receptor, Map<String, Object> mensaje );
    
    public List<Notificacion> notificacionPorIdReceptor(Long id_usuario_receptor);
    
    public Long contarNotificacionesPorReceptor(Long id_usuario_receptor);
    
    
    
}
