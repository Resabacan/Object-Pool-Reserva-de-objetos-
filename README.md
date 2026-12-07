# Object Pool - Reserva de unidades de procesamiento del TendaK 2WD

## 1. Problema y caso de uso

El carrito inteligente TendaK 2WD puede necesitar realizar varias tareas de procesamiento relacionadas con las lecturas de sus sensores. Crear un procesador de trabajo cada vez puede representar un costo innecesario. En este ejemplo se simulan unidades reutilizables de procesamiento que se solicitan a una reserva central y se devuelven cuando terminan su tarea.

> Es una simulación Java del ciclo de vida de recursos; no controla directamente el Arduino ni los motores del carrito.

## 2. Patrón aplicado: Object Pool

`ReservaProcesamiento` administra un conjunto limitado de objetos `UnidadProcesamiento`. El cliente solicita una unidad mediante `adquirir()` y la devuelve mediante `devolver()`.

- La capacidad máxima está definida en `CAPACIDAD_MAXIMA = 2`.
- Si hay una unidad libre, se entrega una existente.
- Si aún no se alcanza la capacidad, se crea una unidad nueva.
- Una unidad prestada no se entrega a otro consumidor hasta que se devuelve.
- La reserva usa métodos sincronizados para proteger el estado cuando hay varios hilos.

## 3. Política de agotamiento

La política es **no bloqueante**: cuando todas las unidades están ocupadas y se alcanza la capacidad máxima, `adquirir()` devuelve `Optional.empty()`. El consumidor debe reconocer ese resultado y decidir si reintenta más tarde o informa que no hay recursos disponibles. El ejemplo imprime un mensaje explícito y continúa.

Devolver una unidad que no pertenece a la reserva o que ya fue devuelta produce `IllegalArgumentException`. Esto evita devoluciones duplicadas y estados inconsistentes.

## 4. Estructura de carpetas

```text
ObjectPool_TendaK_GitHub/
├── src/
│   └── mx/com/cuh/tendak/
│       ├── app/Principal.java
│       ├── pool/ReservaProcesamiento.java
│       └── recurso/UnidadProcesamiento.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.png
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── README.md
```

## 5. Requisitos

- JDK 17 o posterior.
- Terminal o consola.
- No requiere bibliotecas externas.

## 6. Compilar y ejecutar

Desde la carpeta raíz del proyecto:

```bash
mkdir out
javac -encoding UTF-8 -d out src/mx/com/cuh/tendak/recurso/*.java src/mx/com/cuh/tendak/pool/*.java src/mx/com/cuh/tendak/app/*.java
java -cp out mx.com.cuh.tendak.app.Principal
```

Los comandos funcionan en una terminal compatible con `javac` (Windows, macOS o Linux).

## 7. Resultado esperado

```text
=== DEMOSTRACIÓN OBJECT POOL - TENDAK 2WD ===
[Reserva] Se creó la unidad de procesamiento #1.
[Reserva] Se creó la unidad de procesamiento #2.
[Agotamiento] No hay unidades disponibles. Capacidad máxima: 2.
[Unidad #1] Procesando lectura de sensor: 125
[Reserva] Se devolvió la unidad #1.
[Reserva] Se reutilizó la unidad #1.
[Unidad #1] Procesando lectura de sensor: 240
[Estado] Unidades creadas: 2
[Estado] Unidades ocupadas: 2
[Estado] Unidades disponibles: 0
=== FIN DE LA DEMOSTRACIÓN ===
```

Los números de identificación se asignan durante la ejecución. La evidencia principal es que la tercera solicitud falla de forma controlada, y que después de devolver la unidad #1 se vuelve a adquirir esa misma unidad.

## 8. Roles del patrón

| Rol | Clase | Responsabilidad |
|---|---|---|
| Pool / reserva | `ReservaProcesamiento` | Controla capacidad, adquisición, devolución y disponibilidad. |
| Recurso reutilizable | `UnidadProcesamiento` | Representa el objeto costoso que se reutiliza. |
| Cliente | `Principal` | Solicita, utiliza y devuelve recursos; demuestra agotamiento y reutilización. |

## 9. Consideraciones

El ejemplo mantiene el recurso dentro de la reserva después de devolverlo, para reutilizarlo. No implementa destrucción por inactividad ni espera en cola: al agotarse, responde inmediatamente con `Optional.empty()`.
