package proyecto.estructuras;

/**
 * Implementación de un Árbol Binario de Búsqueda (BST).
 * 
 * @param <T> tipo de datos almacenados en el árbol, deben implementar Comparable
 */
public class ArbolBinario<T extends Comparable<T>> {
    private NodoArbol raiz;
    
    /**
     * Clase interna que representa un nodo del árbol.
     */
    private class NodoArbol {
        T dato;
        NodoArbol izquierdo;
        NodoArbol derecho;
        
        /**
         * Crea un nodo con el dato especificado.
         * 
         * @param dato valor almacenado en el nodo
         */
        public NodoArbol(T dato) {
            this.dato = dato;
            this.izquierdo = null;
            this.derecho = null;
        }
    }
    
    /**
     * Crea un árbol binario vacío.
     */
    public ArbolBinario() {
        this.raiz = null;
    }
    
    /**
     * Inserta un nuevo dato en el árbol.
     * 
     * @param dato elemento a insertar
     */
    public void insertar(T dato) {
        raiz = insertarRecursivo(raiz, dato);
    }
    
    private NodoArbol insertarRecursivo(NodoArbol nodo, T dato) {
        if (nodo == null) {
            return new NodoArbol(dato);
        }
        
        int comparacion = dato.compareTo(nodo.dato);
        
        if (comparacion < 0) {
            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato);
        } else if (comparacion > 0) {
            nodo.derecho = insertarRecursivo(nodo.derecho, dato);
        }
        return nodo;
    }
    
    /**
     * Busca un elemento en el árbol.
     * 
     * @param dato valor a buscar
     * @return el elemento encontrado, o {@code null} si no existe
     */
    public T buscar(T dato) {
        return buscarRecursivo(raiz, dato);
    }
    
    private T buscarRecursivo(NodoArbol nodo, T dato) {
        if (nodo == null) {
            return null;
        }
        
        int comparacion = dato.compareTo(nodo.dato);
        
        if (comparacion == 0) {
            return nodo.dato;
        } else if (comparacion < 0) {
            return buscarRecursivo(nodo.izquierdo, dato);
        } else {
            return buscarRecursivo(nodo.derecho, dato);
        }
    }
    
    /**
     * Muestra en consola los elementos del árbol en recorrido en orden (inorder).
     */
    public void mostrarEnOrden() {
        mostrarEnOrdenRecursivo(raiz);
        System.out.println();
    }
    
    private void mostrarEnOrdenRecursivo(NodoArbol nodo) {
        if (nodo != null) {
            mostrarEnOrdenRecursivo(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            mostrarEnOrdenRecursivo(nodo.derecho);
        }
    }
    
    /**
     * Muestra en consola los elementos del árbol en recorrido preorden (preorder).
     */
    public void mostrarPreOrden() {
        mostrarPreOrdenRecursivo(raiz);
        System.out.println();
    }
    
    private void mostrarPreOrdenRecursivo(NodoArbol nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            mostrarPreOrdenRecursivo(nodo.izquierdo);
            mostrarPreOrdenRecursivo(nodo.derecho);
        }
    }
    
    /**
     * Muestra en consola los elementos del árbol en recorrido postorden (postorder).
     */
    public void mostrarPostOrden() {
        mostrarPostOrdenRecursivo(raiz);
        System.out.println();
    }
    
    private void mostrarPostOrdenRecursivo(NodoArbol nodo) {
        if (nodo != null) {
            mostrarPostOrdenRecursivo(nodo.izquierdo);
            mostrarPostOrdenRecursivo(nodo.derecho);
            System.out.print(nodo.dato + " ");
        }
    }
    
    /**
     * Encuentra el valor mínimo almacenado en el árbol.
     * 
     * @return el valor mínimo, o {@code null} si el árbol está vacío
     */
    public T encontrarMinimo() {
        if (raiz == null) {
            return null;
        }
        return encontrarMinimoRecursivo(raiz);
    }
    
    private T encontrarMinimoRecursivo(NodoArbol nodo) {
        if (nodo.izquierdo == null) {
            return nodo.dato;
        }
        return encontrarMinimoRecursivo(nodo.izquierdo);
    }
    
    /**
     * Encuentra el valor máximo almacenado en el árbol.
     * 
     * @return el valor máximo, o {@code null} si el árbol está vacío
     */
    public T encontrarMaximo() {
        if (raiz == null) {
            return null;
        }
        return encontrarMaximoRecursivo(raiz);
    }
    
    private T encontrarMaximoRecursivo(NodoArbol nodo) {
        if (nodo.derecho == null) {
            return nodo.dato;
        }
        return encontrarMaximoRecursivo(nodo.derecho);
    }
    
    /**
     * Elimina un valor del árbol si existe.
     * 
     * @param dato valor a eliminar
     */
    public void eliminar(T dato) {
        raiz = eliminarRecursivo(raiz, dato);
    }
    
    private NodoArbol eliminarRecursivo(NodoArbol nodo, T dato) {
        if (nodo == null) {
            return null;
        }
        
        int comparacion = dato.compareTo(nodo.dato);
        
        if (comparacion < 0) {
            nodo.izquierdo = eliminarRecursivo(nodo.izquierdo, dato);
        } else if (comparacion > 0) {
            nodo.derecho = eliminarRecursivo(nodo.derecho, dato);
        } else {
            if (nodo.izquierdo == null) {
                return nodo.derecho;
            } else if (nodo.derecho == null) {
                return nodo.izquierdo;
            }
            nodo.dato = encontrarMinimoRecursivo(nodo.derecho);
            nodo.derecho = eliminarRecursivo(nodo.derecho, nodo.dato);
        }
        
        return nodo;
    }
    
    /**
     * Verifica si el árbol está vacío.
     * 
     * @return {@code true} si no contiene nodos, {@code false} en caso contrario
     */
    public boolean estaVacio() {
        return raiz == null;
    }
    
    /**
     * Calcula la altura del árbol.
     * 
     * @return número de niveles en el árbol (0 si está vacío)
     */
    public int altura() {
        return alturaRecursiva(raiz);
    }
    
    private int alturaRecursiva(NodoArbol nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + Math.max(alturaRecursiva(nodo.izquierdo), alturaRecursiva(nodo.derecho));
    }
    
    /**
     * Cuenta el número total de nodos en el árbol.
     * 
     * @return cantidad de nodos
     */
    public int contarNodos() {
        return contarNodosRecursivo(raiz);
    }
    
    private int contarNodosRecursivo(NodoArbol nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarNodosRecursivo(nodo.izquierdo) + contarNodosRecursivo(nodo.derecho);
    }
}
