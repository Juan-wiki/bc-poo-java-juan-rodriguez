## Analisis del com.tecnofix.Dominio: Taller de Electrónicos “TecnoFix”
### 1. Identificación de Objetos del com.tecnofix.Dominio
En un taller de reparación de dispositivos electrónicos existen varios elementos importantes que permiten organizar el trabajo y gestionar las reparaciones.
A continuación, se identifican algunos de los objetos principales y secundarios más relevantes.

***
### Objeto Principal: Orden de Reparacion
#### Justificación:
Es el eje central del taller, ya que cada reparación inicia a partir de una orden.
Contiene la información del cliente, del dispositivo, de la falla y del proceso de reparación. Sin una orden registrada no se puede iniciar ningún servicio.

#### Atributos identificados:

- numeroOrden
- cliente
- dispositivo
- descripcionFalla
- estado
- costoEstimado

#### Comportamientos:

- crearOrden()
- actualizarEstado()
- asignarTecnico()
- generarCostoFinal()
- mostrarDetalles()

***
## Objeto Secundario: com.tecnofix.Dominio
#### Justificación:
Es la persona que solicita el servicio técnico y proporciona los datos necesarios para contactar y entregar el dispositivo reparado.

#### Relación con el objeto principal:
Cada orden pertenece a un cliente específico. Un cliente puede tener varias órdenes a lo largo del tiempo.

#### Atributos identificados:

- nombre
- documento
- telefono
- correo

#### Comportamientos:

- registrarCliente()
- actualizarInformacion()
- consultarHistorial()

***
## Objeto Secundario: Dispositivo
#### Justificación:
Es el objeto físico que llega al taller para ser diagnosticado y reparado.
Puede ser un celular, computador, tablet, consola, etc.

#### Relación con el objeto principal:
Cada orden está asociada a un dispositivo.
Un mismo cliente puede traer diferentes dispositivos en distintas órdenes.

#### Atributos identificados:

- tipo
- marca
- modelo
- numeroSerie

#### Comportamientos:

- registrarDispositivo()
- mostrarInformacion()

***
## Objeto Secundario: Técnico
#### Justificación:
Es la persona encargada de realizar los diagnósticos y las reparaciones de los dispositivos.

Relación con el objeto principal:
Una orden puede ser asignada a un técnico, y un técnico puede trabajar en varias órdenes.

#### Atributos identificados:

- nombre
- especialidad
- idTecnico

#### Comportamientos:

- aceptarOrden()
- realizarDiagnostico()
- registrarReparacion()

***
## Objeto Secundario: Inventario de Repuestos
#### Justificación:
Algunas reparaciones requieren piezas o componentes. El inventario permite controlar disponibilidad y costos.

Relación con el objeto principal:
La orden puede necesitar repuestos para completar la reparación.

#### Atributos identificados:

- nombreRepuesto
- cantidad
- precioUnitario

#### Comportamientos:

- descontarRepuesto()
- agregarRepuesto()
- verificarDisponibilidad()

***
## Decisiones de Diseño
#### ¿Por qué seleccioné estos objetos?
Porque representan los elementos básicos que existen realmente en un taller: los clientes, los dispositivos, las órdenes y quienes realizan el servicio.
Son los objetos mínimos necesarios para modelar un sistema de reparaciones.

#### ¿Por qué elegí estos atributos?
Incluyen la información esencial para identificar a cada objeto (como nombre, tipo, número de orden, etc.) y permiten manejar un flujo de trabajo real dentro de un taller.

#### Validaciones consideradas

- Verificar que el número de orden no esté duplicado
- Asegurar que el cliente tenga todos los datos requeridos
- Impedir que una orden cambie de estado sin un técnico asignado
- Confirmar existencia de repuestos antes de usarlos

#### Relaciones identificadas

- com.tecnofix.Dominio → Orden (uno a muchos)
- Técnico → Orden (uno a muchos)
- Dispositivo → Orden (uno a uno por servicio)

***
## Dificultades Encontradas

- Diferenciar entre atributos reales del mundo físico y atributos necesarios dentro del programa.
- Traducir las acciones del taller a métodos en Java.
- Organizar qué información pertenece a cada clase.
- Entender cómo conectar los objetos entre sí para que el dominio tuviera coherencia.

