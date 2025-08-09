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
public class Revista {
    private String nombre;
    private int numero;

    public Revista(String nombre, int numero) {
        this.nombre = nombre;
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Revista: " + nombre + " N°" + numero;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Revista)) return false;
        Revista otra = (Revista) obj;
        return nombre.equals(otra.nombre) && numero == otra.numero;
    }

    @Override
    public int hashCode() {
        return nombre.hashCode() + Integer.hashCode(numero);
    }
}
