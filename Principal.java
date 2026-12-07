package mx.com.cuh.tendak.app;

import java.util.Optional;

import mx.com.cuh.tendak.pool.ReservaProcesamiento;
import mx.com.cuh.tendak.recurso.UnidadProcesamiento;

/**
 * Demuestra adquisición, agotamiento, devolución y reutilización del pool.
 */
public class Principal {
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN OBJECT POOL - TENDAK 2WD ===");

        ReservaProcesamiento reserva = new ReservaProcesamiento(2);

        Optional<UnidadProcesamiento> primera = reserva.adquirir();
        Optional<UnidadProcesamiento> segunda = reserva.adquirir();

        // La tercera solicitud debe agotarse porque las dos unidades están ocupadas.
        Optional<UnidadProcesamiento> tercera = reserva.adquirir();
        if (tercera.isEmpty()) {
            System.out.println("[Cliente] La tercera solicitud fue rechazada "
                + "de forma controlada.");
        }

        UnidadProcesamiento unidadUno = primera.orElseThrow();
        UnidadProcesamiento unidadDos = segunda.orElseThrow();

        unidadUno.procesarLectura(125);
        unidadDos.procesarLectura(180);

        reserva.devolver(unidadUno);

        // La siguiente adquisición debe reutilizar el mismo objeto devuelto.
        UnidadProcesamiento unidadReutilizada = reserva.adquirir().orElseThrow();
        System.out.println("[Comprobación] ¿Se reutilizó la unidad #"
            + unidadUno.obtenerIdentificador() + "? "
            + (unidadUno == unidadReutilizada));

        unidadReutilizada.procesarLectura(240);

        System.out.println("[Estado] Unidades creadas: "
            + reserva.obtenerTotalCreadas());
        System.out.println("[Estado] Unidades ocupadas: "
            + reserva.obtenerCantidadOcupadas());
        System.out.println("[Estado] Unidades disponibles: "
            + reserva.obtenerCantidadDisponibles());

        // Se devuelven los recursos al terminar de usarlos.
        reserva.devolver(unidadReutilizada);
        reserva.devolver(unidadDos);

        System.out.println("=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
