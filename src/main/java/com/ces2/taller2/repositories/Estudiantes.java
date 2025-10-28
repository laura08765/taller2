package com.ces2.taller2.repositories;

import com.ces2.taller2.models.*;
import java.util.List;

public class Estudiantes {

    public static final List<Estudiante> estudiantes;

    static {
        Estudiante e1 = new Estudiante("Mafe Restrepo", Programa.SISTEMAS, Facultad.INGENIERIA);
        e1.agregarNota(1);
        e1.agregarNota(4);
        e1.agregarNota(5);
        e1.agregarNota(3);
        e1.agregarNota(4);

        Estudiante e2 = new Estudiante("Andres Pérez", Programa.INDUSTRIAL, Facultad.INGENIERIA);
        e2.agregarNota(2);
        e2.agregarNota(3);
        e2.agregarNota(5);
        e2.agregarNota(2);
        e2.agregarNota(5);

        Estudiante e3 = new Estudiante("Valeria López", Programa.AMBIENTAL, Facultad.CIENCIAS);
        e3.agregarNota(3);
        e3.agregarNota(1);
        e3.agregarNota(5);
        e3.agregarNota(1);
        e3.agregarNota(3);

        Estudiante e4 = new Estudiante("Pedro Torres", Programa.MECANICA, Facultad.INGENIERIA);
        e4.agregarNota(5);
        e4.agregarNota(4);
        e4.agregarNota(5);
        e4.agregarNota(3);
        e4.agregarNota(2);

        Estudiante e5 = new Estudiante("Maria Gómez", Programa.ELECTRONICA, Facultad.INGENIERIA);
        e5.agregarNota(1);
        e5.agregarNota(2);
        e5.agregarNota(3);
        e5.agregarNota(4);
        e5.agregarNota(5);

        Estudiante e6 = new Estudiante("María López", Programa.ENFERMERIA, Facultad.SALUD);
        e6.agregarNota(3);
        e6.agregarNota(4);
        e6.agregarNota(2);
        e6.agregarNota(5);

        Estudiante e7 = new Estudiante("Juan Torres", Programa.MEDICINA, Facultad.SALUD);
        e7.agregarNota(4);
        e7.agregarNota(5);
        e7.agregarNota(3);
        e7.agregarNota(4);

        Estudiante e8 = new Estudiante("Andrea Rojas", Programa.FISIOTERAPIA, Facultad.SALUD);
        e8.agregarNota(5);
        e8.agregarNota(4);
        e8.agregarNota(3);
        e8.agregarNota(4);

        Estudiante e9 = new Estudiante("Sebastián Moreno", Programa.ODONTOLOGIA, Facultad.SALUD);
        e9.agregarNota(2);
        e9.agregarNota(3);
        e9.agregarNota(4);
        e9.agregarNota(5);

        estudiantes = List.of(e1, e2, e3, e4, e5, e6, e7, e8, e9);
    }
}

