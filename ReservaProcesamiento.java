package mx.com.cuh.tendak.pool;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;

import mx.com.cuh.tendak.recurso.UnidadProcesamiento;

/**
 * Reserva limitada y segura para concurrencia de unidades de procesamiento.
 */
public final class ReservaProcesamiento {
    private final int capacidadMaxima;
    private final Queue<UnidadProcesamiento> disponibles = new ArrayDeque<>();
    private final Set<UnidadProcesamiento> ocupadas = new HashSet<>();
    private int totalCreadas;
    private int siguienteIdentificador = 1;

    public ReservaProcesamiento(int capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero.");
        }
        this.capacidadMaxima = capacidadMaxima;
    }

    /**
     * Entrega un recurso libre, crea uno si hay capacidad o devuelve Optional.empty().
     */
    public synchronized Optional<UnidadProcesamiento> adquirir() {
        UnidadProcesamiento unidad;

        if (!disponibles.isEmpty()) {
            unidad = disponibles.remove();
            ocupadas.add(unidad);
            System.out.println("[Reserva] Se reutilizó la unidad #"
                + unidad.obtenerIdentificador() + ".");
            return Optional.of(unidad);
        }

        if (totalCreadas < capacidadMaxima) {
            unidad = new UnidadProcesamiento(siguienteIdentificador++);
            totalCreadas++;
            ocupadas.add(unidad);
            System.out.println("[Reserva] Se creó la unidad de procesamiento #"
                + unidad.obtenerIdentificador() + ".");
            return Optional.of(unidad);
        }

        System.out.println("[Agotamiento] No hay unidades disponibles. "
            + "Capacidad máxima: " + capacidadMaxima + ".");
        return Optional.empty();
    }

    /**
     * Devuelve un recurso ocupado a la cola de disponibles.
     */
    public synchronized void devolver(UnidadProcesamiento unidad) {
        if (unidad == null || !ocupadas.remove(unidad)) {
            throw new IllegalArgumentException(
                "La unidad es inválida, ajena a la reserva o ya fue devuelta.");
        }

        disponibles.add(unidad);
        System.out.println("[Reserva] Se devolvió la unidad #"
            + unidad.obtenerIdentificador() + ".");
    }

    public synchronized int obtenerTotalCreadas() {
        return totalCreadas;
    }

    public synchronized int obtenerCantidadOcupadas() {
        return ocupadas.size();
    }

    public synchronized int obtenerCantidadDisponibles() {
        return disponibles.size();
    }
}
