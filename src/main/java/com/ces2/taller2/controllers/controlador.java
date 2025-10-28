package com.ces2.taller2.controllers;

import com.ces2.taller2.models.*;
import com.ces2.taller2.repositories.Estudiantes;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Controller
public class controlador {

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/punto1")
    public String punto1(Model model) {
        Stack<Estudiante> estudiantesIng = new Stack<>();
        for (Estudiante e : Estudiantes.estudiantes) {
            if (e.getFacultad() == Facultad.INGENIERIA) {
                estudiantesIng.push(e);
            }
        }


        Coordinador coordinadorIng = new Coordinador("Camilo Gómez", Programa.SISTEMAS, Facultad.INGENIERIA);


        Deque<Estudiante> dequeEstudiantes = new ArrayDeque<>(estudiantesIng);
        coordinadorIng.setEstudiantes(dequeEstudiantes);


        model.addAttribute("titulo", " Punto 1 ");
        model.addAttribute("coordinador", coordinadorIng.getNombre());
        model.addAttribute("facultad", coordinadorIng.getFacultad());
        model.addAttribute("programa", coordinadorIng.getPrograma());
        model.addAttribute("estudiantes", dequeEstudiantes);

        return "resultado";
    }

    @GetMapping("/punto2")
    public String punto2(Model model) {
        Stack<Estudiante> pila = new Stack<>();
        pila.addAll(Estudiantes.estudiantes);

        List<String> resultado = new ArrayList<>();
        ListIterator<Estudiante> listIterator = pila.listIterator();
        while (listIterator.hasNext()) {
            Estudiante e = listIterator.next();
            resultado.add(" Estudiante: " + e.getNombre() + " | Programa: " + e.getPrograma() + " | Facultad: " + e.getFacultad());
        }

        Coordinador c = new Coordinador("Camilo Gómez", Programa.SISTEMAS, Facultad.INGENIERIA);
        Deque<Estudiante> deque = new ArrayDeque<>(pila);
        c.setEstudiantes(deque);

        Iterator<Estudiante> iterator = c.getEstudiantes().iterator();
        resultado.add("────────────");
        resultado.add(" Estudiantes de Camilo Gómez:");
        while (iterator.hasNext()) {
            Estudiante e = iterator.next();
            resultado.add("Nombre " + e.getNombre() + " - " + e.getPrograma() + " (" + e.getFacultad() + ")");
        }

        model.addAttribute("Titulo", " Punto 2 ");
        model.addAttribute("resultado", resultado);
        return "resultado";
    }

    @GetMapping("/punto3")
    public String punto3(Model model) {
        Stack<Estudiante> pila = new Stack<>();
        pila.addAll(Estudiantes.estudiantes);


        Deque<Estudiante> deque = new ArrayDeque<>(pila);


        List<String> resultado = deque.stream()
                .filter(e -> e.getFacultad() == Facultad.SALUD)
                .map(e -> " Estudiante: " + e.getNombre() +
                        " | Facultad: " + e.getFacultad())
                .collect(Collectors.toList());


        model.addAttribute("titulo", " Punto 3 ");
        model.addAttribute("resultado", resultado);

        return "resultado";
    }


    @GetMapping("/punto4")
    public String punto4(Model model) {
        Function<Estudiante, Integer> calcularNotas = e -> e.getNotas().stream().mapToInt(Integer::intValue).sum();

        List<String> resultado = Estudiantes.estudiantes.stream()
                .map(e -> e.getNombre() + ": " + calcularNotas.apply(e) + " notas totales")
                .collect(Collectors.toList());

        model.addAttribute("titulo", " Punto 4 ");
        model.addAttribute("resultado", resultado);
        return "resultado";
    }

    @GetMapping("/punto5")
    public String punto5(Model model) {
        Function<Estudiante, Integer> calcularNotas = e -> e.getNotas().stream().mapToInt(Integer::intValue).sum();
        Estudiante estudianteEjemplo = Estudiantes.estudiantes.get(0);
        int total = estudianteEjemplo.verTotalNotas(calcularNotas);

        List<String> resultado = List.of(
                " El estudiante " + estudianteEjemplo.getNombre() + " tiene un total de " + total + " notas."
        );

        model.addAttribute("titulo", " Punto 5 ");
        model.addAttribute("resultado", resultado);
        return "resultado";
    }
}

