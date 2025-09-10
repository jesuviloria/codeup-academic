package com.codeup.academic;

import com.codeup.academic.domain.Course;
import com.codeup.academic.domain.Student;

// Esta clase es el punto de inicio del programa
public class App {
    public static void main(String[] args) {
        System.out.println("Sistema Académico CodeUp iniciado correctamente");
        Student estudiante = new Student("1", "Ana Pérez");
        Course course = new Course("101", "Programación Java");

        System.out.println("Estudiante: " + estudiante.getNombre() + " (ID: " + estudiante.getId() + ")");
        System.out.println("Curso: " + course.getNombre() + " (Código: " + course.getCodigo() + ")");
    }
}