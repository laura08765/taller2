package com.ces2.taller2.models;

import java.util.ArrayDeque;
import java.util.Deque;

public class Coordinador {
    private String nombre;
    private Programa programa;
    private Facultad facultad;
    private Deque<Estudiante> estudiantes;

    public Coordinador(String nombre, Programa programa, Facultad facultad) {
        this.nombre = nombre;
        this.programa = programa;
        this.facultad = facultad;
        this.estudiantes = new ArrayDeque<>();
    }

    public Coordinador(String nombre, Programa programa, Facultad facultad, Deque<Estudiante> estudiantes) {
        this.nombre = nombre;
        this.programa = programa;
        this.facultad = facultad;
        this.estudiantes = estudiantes;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Programa getPrograma() { return programa; }
    public void setPrograma(Programa programa) { this.programa = programa; }

    public Facultad getFacultad() { return facultad; }
    public void setFacultad(Facultad facultad) { this.facultad = facultad; }

    public Deque<Estudiante> getEstudiantes() { return estudiantes; }
    public void setEstudiantes(Deque<Estudiante> estudiantes) { this.estudiantes = estudiantes; }

    @Override
    public String toString() {
        return "Coordinador{" +
                "nombre='" + nombre + '\'' +
                ", programa=" + programa +
                ", facultad=" + facultad +
                ", estudiantes=" + estudiantes +
                '}';
    }
}
