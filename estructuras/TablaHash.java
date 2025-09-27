package proyecto.estructuras;

/**
 * Implementación de una tabla hash genérica con manejo de colisiones mediante encadenamiento.
 * Ofrece operaciones de inserción, búsqueda y eliminación con complejidad promedio O(1).
 *
 * @param <K> tipo de las claves
 * @param <V> tipo de los valores
 */
public class TablaHash<K, V> {
    private static final int CAPACIDAD_INICIAL = 16;
    private static final double FACTOR_CARGA = 0.75;

    private Entrada<K, V>[] tabla;
    private int tamaño;
    private int capacidad;

    /**
     * Clase interna que representa un par clave-valor.
     *
     * @param <K> tipo de la clave
     * @param <V> tipo del valor
     */
    private static class Entrada<K, V> {
        K clave;
        V valor;
        Entrada<K, V> siguiente;

        /**
         * Crea una nueva entrada con la clave y valor especificados.
         *
         * @param clave clave asociada al valor
         * @param valor valor a almacenar
         */
        public Entrada(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
            this.siguiente = null;
        }
    }

    /**
     * Crea una tabla hash vacía con capacidad inicial predefinida.
     */
    @SuppressWarnings("unchecked")
    public TablaHash() {
        this.capacidad = CAPACIDAD_INICIAL;
        this.tabla = new Entrada[capacidad];
        this.tamaño = 0;
    }

    /**
     * Calcula el índice hash para una clave.
     *
     * @param clave clave cuyo índice se desea calcular
     * @return índice dentro de la tabla
     */
    private int hash(K clave) {
        return Math.abs(clave.hashCode()) % capacidad;
    }

    /**
     * Inserta un par clave-valor en la tabla hash.
     * Si la clave ya existe, su valor es actualizado.
     *
     * @param clave clave del elemento
     * @param valor valor asociado a la clave
     */
    public void insertar(K clave, V valor) {
        if (clave == null) return;

        int indice = hash(clave);
        Entrada<K, V> nuevaEntrada = new Entrada<>(clave, valor);

        if (tabla[indice] == null) {
            tabla[indice] = nuevaEntrada;
        } else {
            Entrada<K, V> actual = tabla[indice];
            while (actual.siguiente != null) {
                if (actual.clave.equals(clave)) {
                    actual.valor = valor; // Actualizar valor existente
                    return;
                }
                actual = actual.siguiente;
            }
            actual.siguiente = nuevaEntrada;
        }

        tamaño++;

        if ((double) tamaño / capacidad > FACTOR_CARGA) {
            redimensionar();
        }
    }

    /**
     * Busca un valor por su clave.
     *
     * @param clave clave del valor a buscar
     * @return el valor asociado, o {@code null} si no se encuentra
     */
    public V buscar(K clave) {
        if (clave == null) return null;

        int indice = hash(clave);
        Entrada<K, V> actual = tabla[indice];

        while (actual != null) {
            if (actual.clave.equals(clave)) {
                return actual.valor;
            }
            actual = actual.siguiente;
        }

        return null;
    }

    /**
     * Elimina un elemento por su clave.
     *
     * @param clave clave del elemento a eliminar
     * @return {@code true} si el elemento fue eliminado, {@code false} si no se encontró
     */
    public boolean eliminar(K clave) {
        if (clave == null) return false;

        int indice = hash(clave);
        Entrada<K, V> actual = tabla[indice];
        Entrada<K, V> anterior = null;

        while (actual != null) {
            if (actual.clave.equals(clave)) {
                if (anterior == null) {
                    tabla[indice] = actual.siguiente;
                } else {
                    anterior.siguiente = actual.siguiente;
                }
                tamaño--;
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }

        return false;
    }

    /**
     * Redimensiona la tabla hash duplicando su capacidad.
     */
    @SuppressWarnings("unchecked")
    private void redimensionar() {
        int nuevaCapacidad = capacidad * 2;
        Entrada<K, V>[] nuevaTabla = new Entrada[nuevaCapacidad];

        for (int i = 0; i < capacidad; i++) {
            Entrada<K, V> actual = tabla[i];
            while (actual != null) {
                int nuevoIndice = Math.abs(actual.clave.hashCode()) % nuevaCapacidad;
                Entrada<K, V> siguiente = actual.siguiente;

                actual.siguiente = nuevaTabla[nuevoIndice];
                nuevaTabla[nuevoIndice] = actual;

                actual = siguiente;
            }
        }

        tabla = nuevaTabla;
        capacidad = nuevaCapacidad;
    }

    /**
     * Verifica si la tabla está vacía.
     *
     * @return {@code true} si no contiene elementos, {@code false} en caso contrario
     */
    public boolean estaVacia() {
        return tamaño == 0;
    }

    /**
     * Retorna el número de elementos almacenados en la tabla.
     *
     * @return cantidad de elementos
     */
    public int tamaño() {
        return tamaño;
    }

    /**
     * Muestra estadísticas básicas de la tabla hash, incluyendo capacidad,
     * número de elementos, factor de carga, buckets ocupados y colisiones.
     */
    public void mostrarEstadisticas() {
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Elementos: " + tamaño);
        System.out.println("Factor de carga: " + (double) tamaño / capacidad);

        int colisiones = 0;
        int bucketsOcupados = 0;

        for (int i = 0; i < capacidad; i++) {
            if (tabla[i] != null) {
                bucketsOcupados++;
                Entrada<K, V> actual = tabla[i];
                int elementosEnBucket = 0;

                while (actual != null) {
                    elementosEnBucket++;
                    actual = actual.siguiente;
                }

                if (elementosEnBucket > 1) {
                    colisiones += elementosEnBucket - 1;
                }
            }
        }

        System.out.println("Buckets ocupados: " + bucketsOcupados);
        System.out.println("Colisiones totales: " + colisiones);
    }
}
