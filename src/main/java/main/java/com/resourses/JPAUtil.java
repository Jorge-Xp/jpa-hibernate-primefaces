/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.resourses;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Jorge
 */
public class JPAUtil {
    
    private static final EntityManagerFactory emf;

    static {

        Map<String, Object> properties = new HashMap<>();

        properties.put(
                "jakarta.persistence.jdbc.driver",
                Config.get("db.driver")
        );

        properties.put(
                "jakarta.persistence.jdbc.url",
                Config.get("db.url")
        );

        properties.put(
                "jakarta.persistence.jdbc.user",
                Config.get("db.user")
        );

        properties.put(
                "jakarta.persistence.jdbc.password",
                Config.get("db.password")
        );

        emf = Persistence.createEntityManagerFactory(
                "JPAPROYECT",
                properties
        );
    }

    public static EntityManager createEntityManager() {
        return emf.createEntityManager();
    }
}
