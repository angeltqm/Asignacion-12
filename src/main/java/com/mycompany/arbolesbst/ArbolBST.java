package com.mycompany.arbolesbst;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author angel
 */
public class ArbolBST {

    private Nodo raiz;

    /**
     * Constructor que inicializa un arbol vacio
     */
    public ArbolBST() {
        this.raiz = null;
    }

    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo nodo, int valor) {
        //Si el arbol esta vacio crea nuevo nodo como raiz
        if (nodo == null) {
            return new Nodo(valor);
        }
        // Si el valor es menor inserta a la izquierda
        if (valor < nodo.getValor()) {
            nodo.setIzquierdo(insertarRecursivo(nodo.getIzquierdo(), valor));
            //Si el valor es mayor inserta a la derecha
        } else if (valor > nodo.getValor()) {
            nodo.setDerecho(insertarRecursivo(nodo.getDerecho(), valor));
            //No insertar valores duplicados
        } else {
            System.out.println("Valor duplicado no se puede insetar " + valor);
        }
        return nodo;
    }

    /**
     * Busca un valor en el arbol
     *
     * @param valor El valor a buscar
     * @return true si el valor existe, false en caso contrario
     */
    public boolean buscar(int valor) {
        return buscarRecursivo(raiz, valor);
    }

    /**
     * Metodo auxiliar para buscar
     *
     * @param nodo El nodo actual
     * @param valor El valor a buscar
     * @return true si se encuentra, false en caso contrario
     */
    private boolean buscarRecursivo(Nodo nodo, int valor) {
        // Caso baso, nodo = null, return false
        if (nodo == null) {
            return false;
        }

        //Si el valor = nodo actual, return true
        if (nodo.getValor() == valor) {
            return true;
        }

        // Buscar recurivamente en el subarbol correspondiente
        if (valor < nodo.getValor()) {
            return buscarRecursivo(nodo.getIzquierdo(), valor);
        } else {
            return buscarRecursivo(nodo.getDerecho(), valor);
        }
    }

    /**
     * Elimina un valor del arbol
     *
     * @param valor El valor a eliminar
     */
    public void eliminar(int valor) {
        raiz = eliminarRecursivo(raiz, valor);
    }

    /**
     * Metodo recursico auxiliar para eliminar
     *
     * @param nodo El nodo actual
     * @param valor El valor a eliminar
     * @return El nodo actualizado
     */
    private Nodo eliminarRecursivo(Nodo nodo, int valor) {
        // Caso arbol vacio/nodo no encontrado
        if (nodo == null) {
            return null;
        }

        //Buscar el nodo
        if (valor < nodo.getValor()) {
            //Buscar en el subarbol izquierdo
            nodo.setIzquierdo(eliminarRecursivo(nodo.getIzquierdo(), valor));
        } else if (valor > nodo.getValor()) {
            //Buscar en el subarbol derecho
            nodo.setDerecho(eliminarRecursivo(nodo.getDerecho(), valor));
        } else {
            //Nodo encontrado

            //Nodo sin hijos
            if (nodo.getIzquierdo() == null && nodo.getDerecho() == null) {
                return null;
            }

            //Nodo con un solo hijo (derecho)
            if (nodo.getIzquierdo() == null) {
                return nodo.getDerecho();
            }

            //Nodo con un solo hijo (izquierdo)
            if (nodo.getDerecho() == null) {
                return nodo.getIzquierdo();
            }

            //Nodo con dos hijos
            //Encontrar el sucesor en orden
            int minimoSucesor = encontrarMinimoValor(nodo.getDerecho());

            //Remplazar el valor del nodo con el sucesor
            nodo.setValor(minimoSucesor);

            //Eliminar el sucesor del subarbol derecho
            nodo.setDerecho(eliminarRecursivo(nodo.getDerecho(), minimoSucesor));
        }
        return nodo;
    }

    /**
     * Encuentra el valor minimo en el subarbol
     *
     * @param nodo La raiz del subarbol
     * @return El valor minimo
     */
    private int encontrarMinimoValor(Nodo nodo) {
        //El minimo es el nodo mas a la inzquierda
        while (nodo.getIzquierdo() != null) {
            nodo = nodo.getIzquierdo();
        }
        return nodo.getValor();
    }

    /**
     * Realiza el recorrido inorden
     */
    public void inorden() {
        System.out.println("Recorrido Inorden: ");
        inordenRecursivo(raiz);
        System.out.println();
    }

    /**
     * Metodo recursivo auxiliar para inorden
     *
     * @param nodo El nodo actual
     */
    private void inordenRecursivo(Nodo nodo) {
        if (nodo != null) {
            // Recorrer subarbol izquierdo
            inordenRecursivo(nodo.getIzquierdo());
            //Visitar el nodo actual
            System.out.println(nodo.getValor() + " ");
            //Recorrer el subarbol derecho
            inordenRecursivo(nodo.getDerecho());
        }
    }

    /**
     * Realiza un recorrido preorden
     */
    public void preorden() {
        System.out.println("Recorrido Preorden: ");
        preordenRecursivo(raiz);
        System.out.println();
    }

    private void preordenRecursivo(Nodo nodo) {
        if (nodo != null) {
            //Visitar nodo actual
            System.out.println(nodo.getValor() + " ");
            //Recorrer el subarbol izquierdo
            preordenRecursivo(nodo.getIzquierdo());
            //Recorrer subarbol derecho
        }
    }

    /**
     * Realiza un recorrido postorden
     */
    public void postorden() {
        System.out.println("Recorrido Postorden: ");
        postordenRecursivo(raiz);
        System.out.println();
    }

    /**
     * Metodo recursivo auxiliar para postorden
     *
     * @param nodo El nodo actual
     */
    private void postordenRecursivo(Nodo nodo) {
        if (nodo != null) {
            //Recorrer subarbol izquierdo
            postordenRecursivo(nodo.getIzquierdo());
            //Recorrer subarbol derecho
            postordenRecursivo(nodo.getDerecho());
            //Visitar el nodo actual
            System.out.println(nodo.getValor() + " ");
        }
    }

    /**
     * Calcula la altura del arbol
     *
     * @return La altura (-1 si esta vacio, 0 si solo tiene raiz)
     */
    public int altura() {
        return alturaRecursiva(raiz);
    }

    /**
     * Metodo recursivo para calcular la altura
     *
     * @param nodo El nodo actual
     * @return La altura del subarbol
     */
    private int alturaRecursiva(Nodo nodo) {
        //Nodo vacio
        if (nodo == null) {
            return -1;
        }

        //Calcular la altura de los subarboles
        int alturaIzq = alturaRecursiva(nodo.getIzquierdo());
        int alturaDer = alturaRecursiva(nodo.getDerecho());

        return 1 + Math.max(alturaIzq, alturaDer);
    }

    /**
     * Cuenta el numero total de nodos en el arbol
     *
     * @return El numero de nodos
     */
    public int contarNodos() {
        return contarNodosRecursivo(raiz);
    }

    /**
     * Metodo recursivo para contar nodos
     *
     * @param nodo El nodo actual
     * @return El numero de nodos en el subarbol
     */
    private int contarNodosRecursivo(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarNodosRecursivo(nodo.getIzquierdo()) + contarNodosRecursivo(nodo.getDerecho());
    }

    /**
     * Encuentra el valor minimo en el arbol
     *
     * @return El valor minimo
     * @throws IllegalStateException si el arbol esta vacio
     */
    public int encontrarMinimo() {
        if (raiz == null) {
            throw new IllegalStateException("El arbol esta vacio");
        }
        Nodo actual = raiz;
        while (actual.getIzquierdo() != null) {
            actual = actual.getIzquierdo();
        }
        return actual.getValor();
    }

    public int encontrarMaximo() {
        if (raiz == null) {
            throw new IllegalStateException("El arbol esta vacio");
        }
        Nodo actual = raiz;

        while (actual.getDerecho() != null) {
            actual = actual.getDerecho();
        }
        return actual.getValor();
    }

    /**
     * Verifica si el arbol esta vacio
     *
     * @return true si el arbol esta vacio, false en caso contrario
     */
    public boolean esVacio() {
        return raiz == null;
    }

    /**
     * Obtiene la raiz del arbol
     *
     * @return El nodo raiz
     */
    public Nodo getRaiz() {
        return raiz;
    }
}
