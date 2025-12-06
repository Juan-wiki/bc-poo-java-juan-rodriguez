# Semana 01 Introduccion POO
***
## 📝 Explicación
***
La Programación Orientada a Objetos (POO) es un paradigma de programación que organiza el software utilizando objetos, que representan elementos del mundo real o abstracto.
Este enfoque permite crear aplicaciones más ordenadas, fáciles de mantener, reutilizables y escalables.

POO es utilizada en lenguajes como Java, Python, C#, C++, PHP, Kotlin, Swift, entre otros.
***
Los 4 pilares fundamentales de la Programación Orientada a Objetos (POO) son:

### Encapsulación:

Consiste en mantener los datos protegidos dentro de una clase, evitando accesos directos desde afuera.
Se controlan mediante métodos como getters y setters.

Esto ayuda a evitar errores, mejorar la seguridad y mantener el orden del código.

### Herencia:

Permite que una clase deriva de otra para reutilizar atributos y métodos ya existentes.
De esta forma se evita repetir código y se pueden crear estructuras más organizadas.
Por ejemplo, una clase Perro puede heredar de Animal y obtener su comportamiento básico.

### Polimorfismo:

Significa que un mismo método puede comportarse de maneras distintas según el objeto que lo utilice.
Esto hace que el código sea flexible y se puedan crear funciones genéricas que se adapten al tipo de objeto.
Por ejemplo, hacerSonido() puede sonar diferente en un Perro, un Gato o un Pájaro.

### Abstracción:

Consiste en centrarse solo en las características esenciales de un objeto y ocultar los detalles internos que no son importantes para el usuario.
Esto simplifica el uso de las clases y permite trabajar sin conocer la lógica interna compleja.
---
Durante la práctica se desarrolló el primer programa utilizando programación orientada a objetos en Java. Se creó una clase que incluía atributos y funciones, y luego se generaron objetos basados en esa estructura. La clase actúa como un plano o plantilla, mientras que los objetos son las instancias reales que se emplean dentro del programa.

Además, se analizaron los puntos fuertes y las limitaciones de este método. La POO facilita escribir código más organizado, protegido y sencillo de actualizar, aunque requiere una buena planificación y puede ser un poco difícil de entender al principio. A pesar de eso, sigue siendo el modelo más usado en la actualidad y el fundamento de la mayoría de los lenguajes modernos.

## 🎯 Objetivos Cumplidos
***
-[x] Implementar clase principal del dominio
-[x] Implementar clase secundaria relacionada
-[x] Crear programa de demostración
-[x] Documentar análisis del dominio

## 📂 Archivos Entregados
***
- `src/com.tecnofix.Dominio.Java` - Establece los datos básicos de un cliente y permite visualizar su información.
- `src/Dispositivo.Java` - Registra las características esenciales de un dispositivo y proporciona los métodos necesarios para consultar sus detalles.
- `src/com.tecnofix.Main.Java` - Inicia la ejecución del programa y coordina las acciones principales entre las clases.
- `src/RepairOrder.Java` - Representa una orden de reparación asociada a un cliente y su dispositivo, almacenando información
- `docs/ANALISIS.md` - Contiene el estudio del dominio del proyecto

## 🚀 Instrucciones de Ejecución
***
```bash
cd src
javac *.java
java com.tecnofix.Main
```

## Salida Esperada para TecnoFix
***

```bash
Orden No.: ORD-001
com.tecnofix.Dominio: Juan Martínez
Dispositivo: Samsung Galaxy A52
Falla Reportada: No enciende
Técnico Asignado: Andrés Robles
Estado: En diagnóstico
Costo Estimado: $80.000
----------------------
Orden No.: ORD-002
com.tecnofix.Dominio: Sofía Ramírez
Dispositivo: Lenovo IdeaPad 3
Falla Reportada: Sobrecalentamiento
Técnico Asignado: Daniela Torres
Estado: En reparación
Costo Estimado: $150.000
----------------------
Orden No.: ORD-003
com.tecnofix.Dominio: Miguel Herrera
Dispositivo: iPhone 12
Falla Reportada: Pantalla táctil fallando
Técnico Asignado: Carlos Medina
Estado: Listo para entregar
Costo Estimado: $320.000
----------------------
com.tecnofix.Dominio: Juan Martínez
Documento: 1032456789
Teléfono: 3205567812
Correo: juan.martinez@correo.com
----------------------
com.tecnofix.Dominio: Sofía Ramírez
Documento: 1009876543
Teléfono: 3217788990
Correo: sofia.ramirez@correo.com
----------------------
com.tecnofix.Dominio: Miguel Herrera
Documento: 1098765432
Teléfono: 3006677889
Correo: miguel.herrera@correo.com
----------------------
```
