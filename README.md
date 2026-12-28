# 🚀 Sistema de Gestión de Expediciones Espaciales - Java

### Proyecto desarrollado para el Primer Parcial de Programación II (UTN Avellaneda).

Este sistema permite la administración avanzada de naves espaciales (Exploración, Cargueros y Cruceros Estelares) bajo un entorno de simulación de misiones, enfocándose en la jerarquía de clases y la integridad de los datos.

## 🏗️ Arquitectura de Software (POO)
El diseño se basa en una arquitectura de clases diseñada para maximizar la reutilización de código y el encapsulamiento:
* **Clases Abstractas:** Implementación de la clase base para definir atributos comunes como nombre, tripulación y año de lanzamiento.
* **Herencia y Polimorfismo:** Derivación de clases específicas con atributos y comportamientos especializados.
* **Interfaces y Enums:** Uso de Enums para tipos de misión (Cartografía, Investigación, Contacto) y contratos de comportamiento para naves capaces de explorar.

## 🛠️ Funcionalidades Técnicas
* **Manejo de Excepciones Personalizadas:** Desarrollo de lógica para evitar duplicidad de naves basadas en nombre y año de lanzamiento, lanzando excepciones propias en caso de error.
* **Gestión de Colecciones:** Administración dinámica de la flota mediante colecciones eficientes de Java.
* **Simulación de Misiones:** Lógica de negocio que diferencia las capacidades operativas de cada nave (ej: los cruceros estelares solo transportan pasajeros y no inician exploración).

## 📊 Diseño y Modelado
Antes de la codificación, se realizó un modelado completo utilizando **UML**, definiendo la visibilidad de atributos, métodos y las relaciones de herencia entre las entidades.

![Diagrama de clases UML](src/ImagenUML/PrograII_Parcial1_DeLeonFernando.png)

## 💻 Tecnologías Utilizadas
* **Lenguaje:** Java SE.
* **Modelado:** UML (Umletino).
* **Conceptos clave:** Herencia, Encapsulamiento, Polimorfismo, Excepciones Personalizadas.

## ▶️ Cómo ejecutarlo

Requisitos: JDK 24 (la versión con la que se compiló el proyecto).

Abrí el proyecto en **NetBeans** y ejecutá la clase `Main`, o desde la terminal, en la carpeta del proyecto:

```bash
javac -d out src/sistemagestionexpedicionesespaciales/*.java
java -cp out sistemagestionexpedicionesespaciales.Main
```

El programa funciona por consola, con un menú de opciones.

---

## Autor

**Fernando De León** — Técnico Universitario en Programación (UTN, Facultad Regional Avellaneda)
[LinkedIn](https://www.linkedin.com/in/fernando-nicolas-de-leon) · [GitHub](https://github.com/Fer-DeLeon)
