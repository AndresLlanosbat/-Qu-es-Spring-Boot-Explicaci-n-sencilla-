package com.example.demo; // Paquete principal del proyecto (raíz)

import org.springframework.boot.SpringApplication; // Clase para arrancar la app
import org.springframework.boot.autoconfigure.SpringBootApplication; // Configuración automática de Spring

@SpringBootApplication // Indica que es una aplicación Spring Boot (activa todo automáticamente)
public class DemoApplication { // Clase principal del proyecto

    public static void main(String[] args) { // Método principal (punto de inicio)
        SpringApplication.run(DemoApplication.class, args); // Arranca el servidor (Tomcat)
    }
}
