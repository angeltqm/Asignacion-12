/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolesbst;

/**
 *
 * @author angel
 */
public class NodoGenerico<T> {
    private T valor;
    private NodoGenerico<T> izquierdo;
    private NodoGenerico<T> derecho;
    
    /**
     * Constructor que inicializa un nodo con un valor
     * @param valor     El valor generico a almacenar
     */
    public NodoGenerico(T valor){
        this.valor = valor;
        this.izquierdo = null;
        this.derecho = null;
    }
    
    //Getters y setters

    public T getValor() {
        return valor;
    }

    public void setValor(T valor) {
        this.valor = valor;
    }

    public NodoGenerico<T> getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoGenerico<T> izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoGenerico<T> getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoGenerico<T> derecho) {
        this.derecho = derecho;
    }
    
    
}
