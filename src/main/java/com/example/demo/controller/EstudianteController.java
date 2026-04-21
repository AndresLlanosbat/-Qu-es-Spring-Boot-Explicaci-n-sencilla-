package com.example.demo.controller; // Paquete donde está el controlador

import org.springframework.web.bind.annotation.*; // Importa anotaciones de Spring (@RestController, @GetMapping, etc)
import java.util.*; // Importa listas (List, ArrayList)
import com.example.demo.model.Estudiante; // Importa la clase Estudiante

@RestController // Indica que esta clase es un controlador REST (responde en JSON)
@RequestMapping("/estudiantes") // Ruta base: http://localhost:8080/estudiantes
public class EstudianteController { // Clase principal del controlador

    List<Estudiante> lista = new ArrayList<>(); // Lista donde se guardan los estudiantes

    public EstudianteController() { // Constructor (se ejecuta al iniciar)
        lista.add(new Estudiante(1, "Juan", 15)); // Agrega estudiante inicial
        lista.add(new Estudiante(2, "Ana", 16)); // Agrega otro estudiante
    }

    @GetMapping // Método GET (consultar datos)
    public List<Estudiante> obtenerEstudiantes() { // Método que devuelve la lista
        return lista; // Retorna todos los estudiantes en formato JSON
    }

    @PostMapping // Método POST (agregar datos)
    public String agregarEstudiante(@RequestBody Estudiante e) { // Recibe un estudiante en JSON
        lista.add(e); // Lo agrega a la lista
        return "Estudiante agregado"; // Mensaje de confirmación
    }
}
