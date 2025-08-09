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
public class Periodico {
     private String nombre;
    private String fecha;

    public Periodico(String nombre, String fecha) {
        this.nombre = nombre;
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Periódico: " + nombre + " Fecha: " + fecha;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Periodico)) return false;
        Periodico otro = (Periodico) obj;
        return nombre.equals(otro.nombre) && fecha.equals(otro.fecha);
    }

    @Override
    public int hashCode() {
        return nombre.hashCode() + fecha.hashCode();
    }
}
