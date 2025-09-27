# 📚 Sistema de Biblioteca con Estructuras de Datos Avanzadas

## 🎯 Descripción del Proyecto
Sistema de gestión de biblioteca que implementa estructuras de datos avanzadas y algoritmos para optimizar las operaciones de préstamo, devolución y búsqueda de libros.  
Desarrollado en **Java** con enfoque en eficiencia y usabilidad.

---

## ⚡ Características Principales

### 🔍 Búsqueda Optimizada Multi-nivel
- **Tabla Hash**: Búsqueda O(1) por título  
- **Árbol Binario**: Búsqueda O(log n) ordenada  
- **Búsqueda lineal**: Backup O(n) garantizado  

### 🎯 Sistema de Prioridades Inteligente
```java
1 - Profesores/Doctores (Urgente) - 7 días
2 - Investigadores (Alta) - 14 días
3 - Estudiantes (Normal) - 21 días
4 - Público general (Baja) - 30 días
```

### 📊 Ordenamiento por Categorías
- Agrupamiento inteligente de libros por categoría  
- Algoritmo de ordenamiento personalizado  
- Interfaz visual clara con estadísticas  

---

## 🏗️ Arquitectura del Sistema
```text
proyecto/
├── src/
│   ├── proyecto/
│   │   ├── estructuras/
│   │   │   ├── Lista.java
│   │   │   ├── Cola.java
│   │   │   ├── Pila.java
│   │   │   ├── TablaHash.java
│   │   │   ├── ArbolBinario.java
│   │   │   └── ColaPrioridad.java
│   │   ├── modelos/
│   │   │   ├── Libro.java
│   │   │   ├── Usuario.java
│   │   │   ├── Prestamo.java
│   │   │   └── PrestamoPrioritario.java
│   │   ├── util/
│   │   │   └── CalculadoraEstadisticas.java
│   │   ├── Biblioteca.java
│   │   └── Proyecto.java
└── README.md
```

---
## 🚀 Instalación y Ejecución

### 🔹 Prerrequisitos
- Java JDK 8 o superior  
- IDE (NetBeans, Eclipse, IntelliJ) o línea de comandos  

### 🔹 Compilación
```bash
# Compilar todo el proyecto
javac -d bin src/proyecto/*.java src/proyecto/**/*.java

# Ejecutar el sistema
java -cp bin proyecto.Proyecto
```

### 🔹 En NetBeans/Eclipse
- Importar el proyecto como proyecto Java existente  
- Ejecutar la clase `Proyecto.java`  
- Seguir las instrucciones del menú interactivo  

---

## 🎮 Menú Principal
```text
🏛️ SISTEMA DE GESTIÓN DE BIBLIOTECA
════════════════════════════════════════════════════════════

📚 GESTIÓN DE CATÁLOGO:
[1] 📖 Agregar nuevo libro al catálogo
[2] 📚 Ver catálogo ordenado por categorías
[3] 🔍 Buscar libro (búsqueda optimizada)

🤝 GESTIÓN DE PRÉSTAMOS:
[4] 📋 Registrar nueva solicitud de préstamo
[5] 🤝 Atender solicitud de préstamo (con prioridades)

↩️ GESTIÓN DE DEVOLUCIONES:
[6] ↩️ Registrar devolución urgente
[7] 🔄 Procesar devolución urgente

📊 REPORTES AVANZADOS:
[8] 📊 Ver reporte completo del sistema
[9] 📈 Generar reporte estadístico avanzado

🚪 SALIR:
[0] 🚪 Salir del sistema
```

---

## 📈 Funcionalidades Destacadas

### 🔍 Búsqueda Inteligente
Tres niveles de búsqueda:  
1. **Tabla Hash (O(1))** - Primera opción, instantánea  
2. **Árbol Binario (O(log n))** - Segunda opción, eficiente  
3. **Búsqueda Lineal (O(n))** - Tercera opción, garantizada  

### 📚 Ordenamiento por Categorías
```java
// Ejemplo de salida:
🏷️  CIENCIA FICCIÓN (3 libros)
[1] 1984 - George Orwell
[2] Viaje al Centro de la Luna - Julio Verne
[3] Viaje al Centro de la Tierra - Julio Verne

🏷️  ROMANCE (2 libros)
[4] Orgullo y Prejuicio - Jane Austen
[5] Romeo y Julieta - William Shakespeare
```

### 🎯 Gestión de Prioridades
- Detección automática de usuarios prioritarios  
- Tiempos de préstamo variables según categoría  
- Atención preferencial en colas de espera  

---

## 🏗️ Estructuras de Datos Implementadas

### 1. Tabla Hash (`TablaHash.java`)
```java
// Búsqueda ultra-rápida O(1)
public class TablaHash<K, V> {
    public void insertar(K clave, V valor);
    public V buscar(K clave);
    public void mostrarEstadisticas();
}
```

### 2. Árbol Binario (`ArbolBinario.java`)
```java
// Búsqueda ordenada O(log n)
public class ArbolBinario<T extends Comparable<T>> {
    public void insertar(T dato);
    public T buscar(T dato);
    public void mostrarEnOrden();
}
```

### 3. Cola de Prioridad (`ColaPrioridad.java`)
```java
// Gestión por urgencia (Heap-based)
public class ColaPrioridad<T extends Comparable<T>> {
    public void encolar(T elemento);
    public T desencolar();
    public boolean estaVacia();
}
```

### 4. Préstamos Prioritarios (`PrestamoPrioritario.java`)
```java
// Extensión con sistema de vencimientos
public class PrestamoPrioritario extends Prestamo {
    private int nivelPrioridad;
    private LocalDate fechaLimite;
    public boolean estaVencido();
    public int diasRestantes();
}
```

---

## 📊 Métricas de Rendimiento
| Operación          | Complejidad | Mejora     | Implementación        |
|--------------------|-------------|------------|-----------------------|
| Búsqueda libro     | O(1) vs O(n)| 10-100x    | Tabla Hash            |
| Inserción libro    | O(1) múltiple | 5x       | Múltiples estructuras |
| Atención préstamos | Por prioridad | Más justo | Cola de prioridad     |
| Ordenamiento       | O(n²) simple | Funcional | Bubble Sort mejorado  |

---

## 🧪 Ejemplos de Uso

### Ejemplo 1: Préstamo Prioritario
```java
// El sistema detecta automáticamente la prioridad
biblioteca.registrarPrestamo("Prof. González", "Cien Años de Soledad");

// Salida automática:
// 🚀 PRÉSTAMO PRIORITARIO REGISTRADO
// 👤 Usuario: Prof. González  
// 🎯 Prioridad: Urgente (7 días)
// ⚡ Encolado en: Cola de Prioridades
```

### Ejemplo 2: Búsqueda Optimizada
```java
biblioteca.buscarLibroOptimizado("1984");

// Salida con métricas:
// ✅ LIBRO ENCONTRADO
// ⚡ Método: Tabla Hash # (O(1))
// ⏱️ Tiempo: 150 nanosegundos
```

---

## 🎓 Aprendizajes Implementados

### 🔹 Estructuras de Datos
- Listas enlazadas - Gestión básica del catálogo  
- Pilas - Devoluciones LIFO  
- Colas - Préstamos FIFO  
- Tablas hash - Búsqueda rápida O(1)  
- Árboles binarios - Búsqueda ordenada O(log n)  
- Colas de prioridad - Gestión por urgencia  

### 🔹 Algoritmos
- Recursividad - Cálculo de estadísticas avanzadas  
- Divide y vencerás - Integrado en búsquedas optimizadas  
- Ordenamiento - Algoritmo personalizado por categorías  
- Búsqueda binaria - Implementada en árbol binario  
---

## 👥 Autor
**Valen** - Estudiante de Ciencias de la Computación  
📌 Desarrollado como proyecto académico de **Estructuras de Datos**
