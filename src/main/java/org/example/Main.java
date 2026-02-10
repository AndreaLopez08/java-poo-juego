package org.example;

import org.example.contenido.Pelicula;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Andrea's cinema 🎞️");

        Pelicula pelicula = new Pelicula();
        pelicula.titulo = "El señor de los anillos";
        pelicula.fechaEstreno = 2001;
        pelicula.genero = "Fantasia";
        pelicula.calificar(4.5);

        System.out.println(pelicula.obtenerFichaTecnica());

//
//
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("¿Cuál es tu nombre?");
//        String nombre = scanner.nextLine();
//
//        System.out.println("¿Cuál es tu edad?");
//        int edad = scanner.nextInt();
//
//        System.out.println("Hola! " + nombre + " tienes " + edad + " años.");

    }
}