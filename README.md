# Serialización de objetos en Java

Práctica de la UD7: pide por consola el nombre y la edad de cuatro personas,
guarda la lista en un fichero binario (`personas.dat`) con `ObjectOutputStream`
y la vuelve a leer con `ObjectInputStream` para mostrarla.

## Contenido

- `src/Persona.java`: clase `Serializable` con nombre y edad.
- `src/Main.java`: lectura por consola, serialización, deserialización e impresión.

## Ejecutar

```sh
cd src
javac Main.java Persona.java
java Main
```

## Tecnologías

Java (`java.io`, `java.nio.file`).

## Autor

Rafael Navarro Rosa
