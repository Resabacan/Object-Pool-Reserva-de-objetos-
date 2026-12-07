# Flujo de trabajo asistido - Object Pool TendaK

## Objetivo

Implementar en Java una reserva de recursos reutilizables para tareas de procesamiento de lecturas de sensores del carrito TendaK 2WD, con capacidad máxima, adquisición, devolución, reutilización y una política explícita de agotamiento.

## Entradas

- Enunciado y criterios de aceptación de Object Pool.
- Contexto del proyecto personal TendaK 2WD.
- Requisitos de entrega: código Java, README, documentación del flujo, UML SVG e infografía PNG.

## Pasos realizados

1. **Análisis:** se identificó la necesidad de reutilizar recursos costosos y limitar cuántos pueden existir.
2. **Caso de uso:** se eligieron unidades de procesamiento simuladas para procesar lecturas de sensores.
3. **Diseño:** se separaron la reserva (`ReservaProcesamiento`), el recurso (`UnidadProcesamiento`) y el cliente (`Principal`).
4. **Capacidad:** se definió un máximo de dos unidades.
5. **Adquisición:** la reserva entrega un recurso libre; si no existe uno libre y no se alcanzó el máximo, crea uno.
6. **Agotamiento:** cuando los dos recursos están ocupados, `adquirir()` devuelve `Optional.empty()` inmediatamente.
7. **Devolución:** el recurso se retira del conjunto de ocupados y vuelve a la cola de disponibles. Una devolución inválida se rechaza.
8. **Concurrencia:** los métodos de adquisición y devolución son sincronizados para evitar entregar el mismo objeto a dos consumidores al mismo tiempo.
9. **Validación:** se compiló y ejecutó el programa, verificando adquisición, agotamiento, devolución y reutilización de la misma instancia.

## Agentes o herramientas utilizadas

- **Asistente de IA:** apoyo para interpretar los criterios, diseñar clases, generar código y preparar documentación inicial.
- **JDK (`javac` y `java`):** compilación y ejecución.
- **Editor o IDE:** revisión de los archivos.
- **Git y GitHub:** control de versiones y publicación del repositorio por el equipo.

## Archivos generados

- `src/mx/com/cuh/tendak/recurso/UnidadProcesamiento.java`
- `src/mx/com/cuh/tendak/pool/ReservaProcesamiento.java`
- `src/mx/com/cuh/tendak/app/Principal.java`
- `README.md`
- `docs/uml/diagrama_clases.svg`
- `docs/uml/diagrama_secuencia.svg`
- `docs/infografia_patron.png`
- `docs/flujo_agentico.md`

## Validación humana del flujo asistido

Antes de entregar, el equipo debe:

- Confirmar que la capacidad máxima sea dos.
- Verificar que cada adquisición entregue una unidad libre o cree una nueva solo si queda capacidad.
- Mantener ocupadas las dos unidades y comprobar que la siguiente solicitud devuelva `Optional.empty()`.
- Devolver una unidad y confirmar que se reutiliza el mismo identificador.
- Comprobar que una devolución repetida o ajena sea rechazada.
- Revisar que los métodos sincronizados protejan las operaciones compartidas.
- Abrir ambos SVG y confirmar que estén dentro de `docs/uml/`.
- Revisar la legibilidad de la infografía.
- Compilar y ejecutar el programa en el equipo de entrega.

La IA apoyó la elaboración inicial; la revisión, comprensión, ejecución y aprobación final corresponden al equipo.
