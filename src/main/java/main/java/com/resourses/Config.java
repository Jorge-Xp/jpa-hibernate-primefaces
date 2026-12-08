/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.resourses;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 *
 * @author Jorge
 */
public class Config {
   
    private static final Properties properties = new Properties();

    static {
        String ruta = "C:\\JPAProyectsConfigurations\\config.properties";

        try (FileInputStream input = new FileInputStream(ruta)) {

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException(
                "No se pudo cargar config.properties desde: " + ruta,
                e
            );
        }
    }
    
    /*//Metodo encargado de buscar dentro del proyecto
    static {
        try (InputStream input =
                 Config.class.getClassLoader()
                     .getResourceAsStream("C:\\JPAProyectsConfigurations\\config.properties")) {

            if (input == null) {
                throw new RuntimeException(
                    "No se encontró config.properties"
                );
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException(
                "Error cargando config.properties", e
            );
        }
    }
    */
    
    public static String get(String key) {
        return properties.getProperty(key);
    }
   
}
