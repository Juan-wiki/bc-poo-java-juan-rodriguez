# Documentación - Semana 05: Polimorfismo

## 1. Sobrecarga (Overloading)

La sobrecarga se implementó en la clase `GestorReparaciones.java` para ofrecer múltiples formas de buscar una `RepairOrder`.

| Método Sobrecargado | Parámetros | Justificación en el Dominio |
| :--- | :--- | :--- |
| `buscarOrden` | `(String codigo)` | Búsqueda rápida por el código único de la orden (ej. REP-001). |
| `buscarOrden` | `(String estado, boolean buscarPorEstado)` | Búsqueda de todas las órdenes que coincidan con un estado (ej. "En Proceso" o "Finalizada"). El boolean diferencia esta búsqueda de otras por String. |
| `buscarOrden` | `(Cliente cliente)` | Búsqueda de todas las órdenes de un cliente específico, útil para la atención al cliente. |

## 2. Sobrescritura (Overriding)

Se sobrescribió el método `obtenerDescripcion()` en la jerarquía `Tecnico` para proporcionar detalles específicos de cada nivel, además de la lógica sobrescrita de `calcularPago()` de la Semana 04.

| Método | Clase Padre (`Tecnico`) | Subclase 1 (`TecnicoSenior`) | Subclase 2 (`TecnicoJunior`) |
| :--- | :--- | :--- | :--- |
| **`calcularPago()`** | `return salarioBaseMensual;` | `return salarioBase + bonoAntiguedad;` | `return salarioBase + bonoCapacitacion;` |
| **`obtenerDescripcion()`**| Muestra nombre y especialidad base. | Agrega el nivel "Senior" y los años de antigüedad. | Agrega el nivel "Junior" y el programa de capacitación. |

## 3. Polimorfismo Dinámico (Dynamic Binding)

El polimorfismo dinámico se demostró en el `Main.java` y en la clase `GestorReparaciones`.

* **Ejemplo en `GestorReparaciones`:** El método `procesarPagoTecnico(Tecnico tecnico)` acepta cualquier tipo de `Tecnico`. Cuando se llama `tecnico.calcularPago()`, el compilador (Dynamic Binding) determina en tiempo de ejecución si debe ejecutar la lógica de `TecnicoSenior` o `TecnicoJunior`, asegurando el cálculo de pago correcto.

* **Ejemplo en `Main.java`:** El `ArrayList<Tecnico> equipoCompleto` almacena instancias de `TecnicoSenior` y `TecnicoJunior`. Al iterar y llamar a `t.obtenerDescripcion()`, se ejecuta el código **sobrescrito** de la clase hija real, demostrando la flexibilidad.

## 4. Beneficios

| Ventaja | Explicación |
| :--- | :--- |
| **Flexibilidad** | Los métodos polimórficos (`asignarTarea`, `procesarPagoTecnico`) pueden trabajar con cualquier técnico futuro que herede de `Tecnico` sin necesidad de modificar el código del gestor. |
| **Extensibilidad** | Si se agrega un nuevo nivel de técnico (ej. `TecnicoLider`), solo necesita sobrescribir `calcularPago()`, y el `GestorReparaciones` lo procesará automáticamente. |
| **Código Limpio** | La sobrecarga en `buscarOrden` mejora la usabilidad al ofrecer opciones de búsqueda claras, y la sobrescritura centraliza las diferencias de comportamiento en las clases hijas. |