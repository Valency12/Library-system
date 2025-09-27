package proyecto.estructuras;

/**
 * Implementación de una Lista Simplemente Enlazada genérica.
 *
 * @param <T> tipo de datos que contendrá la lista
 */
public class Lista<T> {
    public Nodo<T> cabeza;

    /**
     * Clase interna que representa un nodo de la lista.
     *
     * @param <T> tipo de dato almacenado en el nodo
     */
    public static class Nodo<T> {
        public T dato;
        public Nodo<T> siguiente;

        /**
         * Crea un nuevo nodo con el dato especificado.
         *
         * @param dato valor a almacenar en el nodo
         */
        public Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    /**
     * Crea una lista vacía.
     */
    public Lista() {
        cabeza = null;
    }

    /**
     * Retorna el nodo cabeza de la lista.
     *
     * @return nodo inicial de la lista
     */
    public Nodo<T> getCabeza() {
        return cabeza;
    }

    /**
     * Inserta un elemento al final de la lista.
     *
     * @param dato valor a insertar
     */
    public void insertar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    /**
     * Elimina el primer nodo que contenga el valor especificado.
     *
     * @param dato valor a eliminar
     * @return {@code true} si el elemento fue eliminado, {@code false} en caso contrario
     */
    public boolean eliminar(T dato) {
        if (cabeza == null) return false;

        if (cabeza.dato.equals(dato)) {
            cabeza = cabeza.siguiente;
            return true;
        }

        Nodo<T> actual = cabeza;
        while (actual.siguiente != null && !actual.siguiente.dato.equals(dato)) {
            actual = actual.siguiente;
        }

        if (actual.siguiente != null) {
            actual.siguiente = actual.siguiente.siguiente;
            return true;
        }
        return false;
    }

    /**
     * Busca un elemento en la lista.
     *
     * @param dato valor a buscar
     * @return {@code true} si el valor está en la lista, {@code false} si no se encuentra
     */
    public boolean buscar(T dato) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.dato.equals(dato)) {
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    /**
     * Muestra todos los elementos de la lista con un formato enumerado.
     */
    public void mostrar() {
        Nodo<T> actual = cabeza;
        int contador = 1;
        while (actual != null) {
            System.out.println("[" + contador + "] " + actual.dato);
            actual = actual.siguiente;
            contador++;
        }
    }

    /**
     * Muestra el contenido de la lista con formato enumerado.
     * Si la lista está vacía, muestra un mensaje indicándolo.
     */
    public void mostrarContenido() {
        Nodo<T> actual = cabeza;
        int contador = 1;
        while (actual != null) {
            System.out.println("[" + contador + "] " + actual.dato);
            actual = actual.siguiente;
            contador++;
        }
        if (cabeza == null) {
            System.out.println("📭 (Vacío)");
        }
    }

    /**
     * Cuenta el número de elementos en la lista.
     *
     * @return cantidad de nodos en la lista
     */
    public int contarElementos() {
        int count = 0;
        Nodo<T> actual = cabeza;
        while (actual != null) {
            count++;
            actual = actual.siguiente;
        }
        return count;
    }

    /**
     * Verifica si la lista está vacía.
     *
     * @return {@code true} si no contiene elementos, {@code false} en caso contrario
     */
    public boolean estaVacia() {
        return cabeza == null;
    }
}
