package com.example.demo.model; // Paquete donde está el modelo (datos)

public class Estudiante { // Clase que representa un estudiante

    private int id; // Atributo: identificador del estudiante
    private String nombre; // Atributo: nombre del estudiante
    private int edad; // Atributo: edad del estudiante

    public Estudiante(int id, String nombre, int edad) { // Constructor (crear objeto)
        this.id = id; // Asigna el id recibido
        this.nombre = nombre; // Asigna el nombre recibido
        this.edad = edad; // Asigna la edad recibida
    }

    public int getId() { return id; } // Devuelve el id
    public String getNombre() { return nombre; } // Devuelve el nombre
    public int getEdad() { return edad; } // Devuelve la edad
}