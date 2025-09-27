package proyecto.modelos;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Extensión de Prestamo que incluye información de prioridad
 */
public class PrestamoPrioritario extends Prestamo implements Comparable<PrestamoPrioritario> {
    private int nivelPrioridad; // 1=Urgente, 2=Alta, 3=Normal, 4=Baja
    private LocalDate fechaLimite;
    private LocalDate fechaSolicitud;
    private boolean esUrgente;
    
    /**
     * Constructor completo
     */
    public PrestamoPrioritario(Usuario usuario, Libro libro, int nivelPrioridad) {
        super(usuario, libro);
        this.nivelPrioridad = nivelPrioridad;
        this.fechaSolicitud = LocalDate.now();
        this.fechaLimite = calcularFechaLimite();
        this.esUrgente = (nivelPrioridad == 1);
    }
    
    /**
     * Calcula la fecha límite según la prioridad
     */
    private LocalDate calcularFechaLimite() {
        int dias;
        switch (nivelPrioridad) {
            case 1: // Urgente
                dias = 7;  // 1 semana
                break;
            case 2: // Alta
                dias = 14; // 2 semanas
                break;
            case 3: // Normal
                dias = 21; // 3 semanas
                break;
            default: // Baja
                dias = 30; // 1 mes
        }
        return fechaSolicitud.plusDays(dias);
    }
    
    // Getters
    public int getNivelPrioridad() {
        return nivelPrioridad;
    }
    
    public LocalDate getFechaLimite() {
        return fechaLimite;
    }
    
    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }
    
    public boolean esUrgente() {
        return esUrgente;
    }
    
    /**
     * Verifica si el préstamo está vencido
     */
    public boolean estaVencido() {
        return LocalDate.now().isAfter(fechaLimite);
    }
    
    /**
     * Días restantes para la devolución
     */
    public int diasRestantes() {
        return (int) java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), fechaLimite);
    }
    
    /**
     * Compara por prioridad (para la cola de prioridad)
     */
    @Override
    public int compareTo(PrestamoPrioritario otro) {
        // Primero por nivel de prioridad (menor número = mayor prioridad)
        int comparacionPrioridad = Integer.compare(this.nivelPrioridad, otro.nivelPrioridad);
        if (comparacionPrioridad != 0) {
            return comparacionPrioridad;
        }
        
        // Luego por fecha de solicitud (más antigua = mayor prioridad)
        return this.fechaSolicitud.compareTo(otro.fechaSolicitud);
    }
    
    /**
     * Representación en String con información de prioridad
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String prioridadStr;
        
        switch (nivelPrioridad) {
            case 1: prioridadStr = "URGENTE"; break;
            case 2: prioridadStr = "ALTA"; break;
            case 3: prioridadStr = "NORMAL"; break;
            default: prioridadStr = "BAJA";
        }
        
        return super.toString() + " [Prioridad: " + prioridadStr + 
               ", Vence: " + fechaLimite.format(formatter) + 
               ", Días restantes: " + diasRestantes() + "]";
    }
    
    /**
     * Obtiene el nombre de la prioridad
     */
    public String getNombrePrioridad() {
        switch (nivelPrioridad) {
            case 1: return "Urgente";
            case 2: return "Alta";
            case 3: return "Normal";
            case 4: return "Baja";
            default: return "Desconocida";
        }
    }
}