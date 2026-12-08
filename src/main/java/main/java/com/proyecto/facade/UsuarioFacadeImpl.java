/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 
package main.java.com.proyecto.facade;

import main.java.com.proyecto.entity.Usuario;

/**
 *
 * @author Jorge
 */
public interface UsuarioFacadeImpl {
    
    public void crear(Usuario usuario);
    
    public void actualizar(Usuario usuario);
    
    public Usuario leerPorId(Usuario usuario);
    
    public void eliminar(Long id);
    
    public Usuario verificarUsuario(String usuario, String contra);
}
