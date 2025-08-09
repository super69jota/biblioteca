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
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Biblioteca <T> {
    private List<T> coleccion;

    public Biblioteca(boolean usarArrayList) {
        if (usarArrayList) {
            coleccion = new ArrayList<>();
        } else {
            coleccion = new LinkedList<>();
        }
    }

    public void agregar(T elemento) {
        coleccion.add(elemento);
    }

    public boolean eliminar(T elemento) {
        return coleccion.remove(elemento);
    }

    public boolean buscar(T elemento) {
        return coleccion.contains(elemento);
    }

    public void mostrar() {
        for (T elemento : coleccion) {
            System.out.println(elemento);
        }
    }

    public List<T> obtenerColeccion() {
        return coleccion;
    }

    public static <E> void imprimirElementos(List<E> lista) {
        System.out.println("Imprimiendo lista desde método estático:");
        for (E elem : lista) {
            System.out.println(elem);
        }
    }
}
