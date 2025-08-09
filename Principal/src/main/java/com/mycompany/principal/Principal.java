/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.principal;

/**
 *
 * @author Lab 4-PC
 */
public class Principal {
    public static void main(String[] args) {
        Biblioteca<Libro> bLibros = new Biblioteca<>(true);
        Biblioteca<Revista> bRevistas = new Biblioteca<>(false);
        Biblioteca<Periodico> bPeriodicos = new Biblioteca<>(true);
        Biblioteca<Tesis> bTesis = new Biblioteca<>(false);

        Libro l1 = new Libro("1984", "George Orwell");
        Libro l2 = new Libro("El Principito", "Antoine de Saint-Exupéry");

        Revista r1 = new Revista("Time", 320);
        Revista r2 = new Revista("Forbes", 150);

        Periodico p1 = new Periodico("El País", "2025-08-08");
        Periodico p2 = new Periodico("La Nación", "2025-08-09");

        Tesis t1 = new Tesis("Ana Pérez", "Inteligencia Artificial");
        Tesis t2 = new Tesis("Luis Gómez", "Energías Renovables");

        bLibros.agregar(l1);
        bLibros.agregar(l2);

        bRevistas.agregar(r1);
        bRevistas.agregar(r2);

        bPeriodicos.agregar(p1);
        bPeriodicos.agregar(p2);

        bTesis.agregar(t1);
        bTesis.agregar(t2);

        System.out.println("Libros:");
        bLibros.mostrar();

        System.out.println("\nRevistas:");
        bRevistas.mostrar();

        System.out.println("\nPeriódicos:");
        bPeriodicos.mostrar();

        System.out.println("\nTesis:");
        bTesis.mostrar();

        bLibros.eliminar(l2);
        System.out.println("\nLibros después de eliminar uno:");
        bLibros.mostrar();

        System.out.println("\n¿Existe 1984 en libros? " + bLibros.buscar(l1));
        System.out.println("¿Existe Forbes en revistas? " + bRevistas.buscar(r2));

        System.out.println("\nImprimir tesis desde método estático:");
        Biblioteca.imprimirElementos(bTesis.obtenerColeccion());
    }
}
