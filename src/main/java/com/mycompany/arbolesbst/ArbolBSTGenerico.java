/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolesbst;

/**
 *
 * @author angel
 */
public class ArbolBSTGenerico<T extends Comparable<T>> {

    private NodoGenerico<T> raiz;

    public ArbolBSTGenerico() {
        this.raiz = null;
    }

    public void insertar(T valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private NodoGenerico<T> insertarRecursivo(NodoGenerico<T> nodo, T valor) {
        if (nodo == null) {
            return new NodoGenerico<>(valor);
        }

        // Usamos compareTo para decidir la ruta
        if (valor.compareTo(nodo.getValor()) < 0) {
            nodo.setIzquierdo(insertarRecursivo(nodo.getIzquierdo(), valor));
        } else if (valor.compareTo(nodo.getValor()) > 0) {
            nodo.setDerecho(insertarRecursivo(nodo.getDerecho(), valor));
        } else {
            // Valor duplicado 
            System.out.println("Valor duplicado, no se inserta: " + valor);
        }
        return nodo;
    }

    /**
     * Realiza un recorrido inorden (Izq - Raiz - Der)
     */
    public void inorden() {
        inordenRecursivo(raiz);
    }

    private void inordenRecursivo(NodoGenerico<T> nodo) {
        if (nodo != null) {
            inordenRecursivo(nodo.getIzquierdo());
            System.out.println(nodo.getValor());
            inordenRecursivo(nodo.getDerecho());
        }
    }

    /**
     * Método auxiliar para encontrar el valor máximo 
     */
    public T encontrarMaximo() {
        if (raiz == null) {
            throw new IllegalStateException("El arbol esta vacio");
        }
        NodoGenerico<T> actual = raiz;
        while (actual.getDerecho() != null) {
            actual = actual.getDerecho();
        }
        return actual.getValor();
    }

    public boolean esVacio() {
        return raiz == null;
    }

    /**
     * Devuelve la raiz
     */
    public NodoGenerico<T> getRaiz() {
        return raiz;
    }

    /**
     * Cuenta el numero total de nodos en el arbol
     */
    public int contarNodos() {
        return contarNodosRecursivo(raiz);
    }

    private int contarNodosRecursivo(NodoGenerico<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarNodosRecursivo(nodo.getIzquierdo()) + contarNodosRecursivo(nodo.getDerecho());
    }
}
