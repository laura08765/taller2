package com.ces2.taller2.models;

import java.util.Stack;
import java.util.function.Function;

public class Estudiante {
    private String nombre;
    private Programa programa;
    private Facultad facultad;
    private Stack<Integer> notas = new Stack<>();

    public Estudiante() {}

    public Estudiante(String nombre, Programa programa, Facultad facultad) {
        this.nombre = nombre;
        this.programa = programa;
        this.facultad = facultad;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Programa getPrograma() { return programa; }
    public void setPrograma(Programa programa) { this.programa = programa; }

    public Facultad getFacultad() { return facultad; }
    public void setFacultad(Facultad facultad) { this.facultad = facultad; }

    public Stack<Integer> getNotas() { return notas; }

    public void agregarNota(int nota) {
        notas.push(nota);
    }

    public int verTotalNotas(Function<Estudiante, Integer> funcion) {
        return funcion.apply(this);
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", programa=" + programa +
                ", facultad=" + facultad +
                ", notas=" + notas +
                '}';
    }
}

