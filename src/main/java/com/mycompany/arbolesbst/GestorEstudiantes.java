/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolesbst;

/**
 *
 * @author angel
 */
public class GestorEstudiantes {

    private ArbolBSTGenerico<Estudiante> arbol;

    public GestorEstudiantes() {
        arbol = new ArbolBSTGenerico<>();
    }

    /**
     * Agrega un estudante al sistema
     *
     * @param nombre Nombre del estudiante
     * @param calificacion Calificacion del estudiante
     */
    public void agregarEstudiante(String nombre, int calificacion) {
        // Validar que la calificación no sea un duplicado
        Estudiante estudiante = new Estudiante(nombre, calificacion);
        arbol.insertar(estudiante);
        System.out.println("Estudiante agregado: " + estudiante);
    }

    /**
     * Muestra todos los estudiantes ordenados por calificacion
     */
    public void mostrarEstudiantes() {
        System.out.println("\n=== Estudiantes ordenados por calificacion ===");
        if (arbol.esVacio()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        arbol.inorden();
    }

    /**
     * Encuentra estudiantes en un rango de calificaciones
     *
     * @param min Calificacion minima
     * @param max Calificacion maxima
     */
    public void estudiantesEnRango(int min, int max) {
        System.out.println("\nEstudiantes con calificacion entre "
                + min + " y " + max + ":");
        buscarEnRangoRecursivo(arbol.getRaiz(), min, max);
    }

    /**
     * Helper recursivo para buscar en un rango
     */
    private void buscarEnRangoRecursivo(NodoGenerico<Estudiante> nodo, int min, int max) {
        if (nodo == null) {
            return;
        }

        Estudiante actual = nodo.getValor();

        //Si la calificación actual es mayor que min
        if (actual.getCalificacion() > min) {
            buscarEnRangoRecursivo(nodo.getIzquierdo(), min, max);
        }

        //Si la calificación actual está dentro del rango [min, max]
        if (actual.getCalificacion() >= min && actual.getCalificacion() <= max) {
            System.out.println(actual);
        }

        //Si la calificación actual es menor que 'max'
        if (actual.getCalificacion() < max) {
            buscarEnRangoRecursivo(nodo.getDerecho(), min, max);
        }
    }

    /**
     * Calcula el promedio de todas las calificaciones
     */
    public double promedioCalificaciones() {
        int totalNodos = arbol.contarNodos();
        if (totalNodos == 0) {
            return 0.0;
        }

        double sumaTotal = sumarCalificacionesRecursivo(arbol.getRaiz());
        return sumaTotal / totalNodos;
    }

    /**
     * Helper recursivo para sumar todas las calificaciones del árbol.
     */
    private double sumarCalificacionesRecursivo(NodoGenerico<Estudiante> nodo) {
        if (nodo == null) {
            return 0;
        }

        // Suma la calificación de este nodo + la suma de la izquierda + la suma de la derecha
        return nodo.getValor().getCalificacion()
                + sumarCalificacionesRecursivo(nodo.getIzquierdo())
                + sumarCalificacionesRecursivo(nodo.getDerecho());
    }

    /**
     * Encuentra al estudiante con la mejor calificacion
     */
    public Estudiante mejorEstudiante() {
        if (arbol.esVacio()) {
            System.out.println("No hay estudiantes para mostrar.");
            return null;
        }
        return arbol.encontrarMaximo();
    }

    /**
     * Cuenta cuantos estudiantes aprobaron (>= 70)
     */
    public int contarAprobados() {
        return contarAprobadosRecursivo(arbol.getRaiz(), 70);
    }

    /**
     * Helper recursivo para contar nodos que cumplen una condicion
     */
    private int contarAprobadosRecursivo(NodoGenerico<Estudiante> nodo, int calificacionMinima) {
        if (nodo == null) {
            return 0;
        }

        int cuenta = 0;
        // Comprobar si el nodo actual aprueba
        if (nodo.getValor().getCalificacion() >= calificacionMinima) {
            cuenta = 1;
        }

        // Sumar los aprobados de la izquierda y la derecha
        return cuenta
                + contarAprobadosRecursivo(nodo.getIzquierdo(), calificacionMinima)
                + contarAprobadosRecursivo(nodo.getDerecho(), calificacionMinima);
    }
}
