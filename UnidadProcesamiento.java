package mx.com.cuh.tendak.recurso;

/**
 * Recurso reutilizable que simula una unidad de procesamiento de sensores.
 */
public final class UnidadProcesamiento {
    private final int identificador;

    public UnidadProcesamiento(int identificador) {
        this.identificador = identificador;
    }

    public int obtenerIdentificador() {
        return identificador;
    }

    public void procesarLectura(int lecturaSensor) {
        System.out.println("[Unidad #" + identificador
            + "] Procesando lectura de sensor: " + lecturaSensor);
    }
}
