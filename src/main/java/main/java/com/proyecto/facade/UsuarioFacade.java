/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.proyecto.facade;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Map;
import main.java.com.proyecto.entity.Usuario;

/**
 *
 * @author Jorge
 */
@ApplicationScoped
public class UsuarioFacade extends AbstractFacade<Usuario> implements UsuarioFacadeImpl {
    
    
    @PersistenceContext(unitName = "JPAPROYECT")
    private EntityManager em;

    public UsuarioFacade() {
        super(Usuario.class);
    }

    @Override
    public void crear(Usuario usuario) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void actualizar(Usuario usuario) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Usuario leerPorId(Usuario usuario) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void eliminar(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public Usuario verificarUsuario(String usuario, String contra) {

        try {

            Usuario user = findSingle(
                    "SELECT u FROM Usuario u " +
                    "WHERE u.username = :username " +
                    "AND u.password = :password",

                    Usuario.class,

                    Map.of(
                            "username", usuario,
                            "password", contra
                    )
            );

            if (user != null) {
                System.out.println("Usuario encontrado: " + user.getEmail());
            } else {
                System.out.println("Usuario no encontrado");
            }

            return user;

        } catch (Exception e) {

            System.out.println(
                    "Error en UsuarioFacade - verificarUsuario"
            );

            e.printStackTrace();

            return null;
        }
    }
}
