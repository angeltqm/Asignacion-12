/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolesbst;

/**
 *
 * @author angel
 */
public class Estudiante implements Comparable<Estudiante> {

    private String nombre;
    private int calificacion;

    public Estudiante(String nombre, int calificacion) {
        this.nombre = nombre;
        this.calificacion = calificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public int compareTo(Estudiante otro) {
        /**
         * Ordena por calificacion Devuelve < 0 si esta calificacion es menor
         * Devuelve 0 si son iguales
         * Devuelve >0 si esta calificacion es mayor
         */
        return Integer.compare(this.calificacion, otro.calificacion);
    }

    /**
     * Representacion en string para imprimir facilmente
     *
     * @return Nombre del estudiante y calificacion
     */
    @Override
    public String toString() {
        return "Estudante[" + nombre + ", Calificacion: " + calificacion + "]";
    }
}
