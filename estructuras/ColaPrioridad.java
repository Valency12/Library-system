package proyecto.estructuras;

import java.util.NoSuchElementException;

/**
 * Implementación de una Cola de Prioridad usando un Heap Máximo.
 * 
 * @param <T> tipo de datos almacenados en la cola, deben implementar Comparable
 */
public class ColaPrioridad<T extends Comparable<T>> {
    private static final int CAPACIDAD_INICIAL = 10;
    private T[] heap;
    private int tamaño;
    
    /**
     * Crea una cola de prioridad vacía con capacidad inicial predeterminada.
     */
    @SuppressWarnings("unchecked")
    public ColaPrioridad() {
        this.heap = (T[]) new Comparable[CAPACIDAD_INICIAL];
        this.tamaño = 0;
    }
    
    /**
     * Inserta un elemento en la cola de prioridad.
     * 
     * @param elemento valor a insertar
     * @throws IllegalArgumentException si el elemento es {@code null}
     */
    public void encolar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Elemento no puede ser nulo");
        }
        
        if (tamaño >= heap.length - 1) {
            redimensionar();
        }
        
        tamaño++;
        heap[tamaño] = elemento;
        flotar(tamaño);
    }
    
    /**
     * Extrae y retorna el elemento con mayor prioridad.
     * 
     * @return elemento con mayor prioridad
     * @throws NoSuchElementException si la cola está vacía
     */
    public T desencolar() {
        if (estaVacia()) {
            throw new NoSuchElementException("Cola de prioridad vacía");
        }
        
        T maximo = heap[1];
        intercambiar(1, tamaño);
        heap[tamaño] = null;
        tamaño--;
        hundir(1);
        
        return maximo;
    }
    
    /**
     * Retorna el elemento con mayor prioridad sin eliminarlo.
     * 
     * @return elemento con mayor prioridad
     * @throws NoSuchElementException si la cola está vacía
     */
    public T frente() {
        if (estaVacia()) {
            throw new NoSuchElementException("Cola de prioridad vacía");
        }
        return heap[1];
    }
    
    /**
     * Verifica si la cola está vacía.
     * 
     * @return {@code true} si no contiene elementos, {@code false} en caso contrario
     */
    public boolean estaVacia() {
        return tamaño == 0;
    }
    
    /**
     * Retorna el número de elementos en la cola.
     * 
     * @return cantidad de elementos
     */
    public int tamaño() {
        return tamaño;
    }
    
    /**
     * Reorganiza el heap haciendo flotar un elemento hacia arriba.
     * 
     * @param indice posición del elemento a flotar
     */
    private void flotar(int indice) {
        while (indice > 1 && menor(indice / 2, indice)) {
            intercambiar(indice, indice / 2);
            indice = indice / 2;
        }
    }
    
    /**
     * Reorganiza el heap hundiendo un elemento hacia abajo.
     * 
     * @param indice posición del elemento a hundir
     */
    private void hundir(int indice) {
        while (2 * indice <= tamaño) {
            int hijo = 2 * indice;
            
            if (hijo < tamaño && menor(hijo, hijo + 1)) {
                hijo++;
            }
            
            if (!menor(indice, hijo)) {
                break;
            }
            
            intercambiar(indice, hijo);
            indice = hijo;
        }
    }
    
    /**
     * Determina si el elemento en la posición i es menor que el de la posición j.
     * 
     * @param i índice del primer elemento
     * @param j índice del segundo elemento
     * @return {@code true} si heap[i] es menor que heap[j]
     */
    private boolean menor(int i, int j) {
        return heap[i].compareTo(heap[j]) < 0;
    }
    
    /**
     * Intercambia dos elementos en el heap.
     * 
     * @param i índice del primer elemento
     * @param j índice del segundo elemento
     */
    private void intercambiar(int i, int j) {
        T temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
    
    /**
     * Duplica la capacidad del array interno del heap.
     */
    @SuppressWarnings("unchecked")
    private void redimensionar() {
        T[] nuevoHeap = (T[]) new Comparable[heap.length * 2];
        System.arraycopy(heap, 1, nuevoHeap, 1, tamaño);
        heap = nuevoHeap;
    }
    
    /**
     * Muestra el contenido de la cola de prioridad en orden de prioridad
     * sin modificar su estado final.
     */
    public void mostrarContenido() {
        if (estaVacia()) {
            System.out.println("(Vacío)");
            return;
        }
        
        ColaPrioridad<T> copia = new ColaPrioridad<>();
        
        System.out.println("Contenido de la cola de prioridad (ordenado por prioridad):");
        while (!estaVacia()) {
            T elemento = desencolar();
            System.out.println("- " + elemento);
            copia.encolar(elemento);
        }
        
        while (!copia.estaVacia()) {
            encolar(copia.desencolar());
        }
    }
}
