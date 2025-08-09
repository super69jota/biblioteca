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
public class Tesis {
    private String autor;
    private String tema;

    public Tesis(String autor, String tema) {
        this.autor = autor;
        this.tema = tema;
    }

    @Override
    public String toString() {
        return "Tesis de: " + autor + " Tema: " + tema;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Tesis)) return false;
        Tesis otra = (Tesis) obj;
        return autor.equals(otra.autor) && tema.equals(otra.tema);
    }

    @Override
    public int hashCode() {
        return autor.hashCode() + tema.hashCode();
    }
}
