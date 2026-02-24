# Patrones de Diseño en Java: Builder y Factory

Proyecto de práctica en Java donde se implementan, hasta el momento, dos patrones creacionales:

- `Builder`
- `Factory`

## Objetivo

Documentar y demostrar cómo aplicar patrones de diseño para:

- Construir objetos complejos de forma legible y segura (`Builder`).
- Desacoplar la selección/creación de implementaciones concretas (`Factory`).

## Tecnologías

- Java 21 (configurado en `pom.xml`)
- Maven

## Estructura del proyecto

```text
src/main/java/org/diegopacco
├── Main.java
└── designpatterns
    ├── builder
    │   ├── BuilderMain.java
    │   └── Computer.java
    └── factory
        ├── BankAccount.java
        ├── CuentasBancoFactory.java
        ├── FactoryMain.java
        └── BankImpl
            ├── BancoBCP.java
            └── BancoInterbank.java
```

## Patrón Builder

### Problema que resuelve

Cuando una clase tiene muchos atributos (obligatorios y opcionales), usar un constructor largo hace el código difícil de leer y mantener.

### Implementación actual

Clase principal: `Computer`

- Campos obligatorios: `cpu`, `ram`
- Campos opcionales: `gpu`, `ssd`, `rgb`, `liquidCooling`
- Constructor de `Computer` es privado y recibe un `Builder`
- Clase interna estática `Computer.Builder` expone una API fluida (encadenable)

### Flujo de construcción

1. Se instancia `new Computer.Builder(cpu, ram)` con los campos obligatorios.
2. Se configuran opcionales con métodos como `.gpu(...)`, `.ssd(...)`, `.rgb(...)`.
3. Se llama `.build()` para obtener el objeto final.

### Ejemplo de uso

```java
Computer basicPC = new Computer.Builder("Intel i5", "16GB")
        .ssd("512GB")
        .build();

Computer gamerPC = new Computer.Builder("Ryzen 7", "32GB")
        .gpu("RTX 4070")
        .ssd("1TB")
        .rgb(true)
        .liquidCooling(true)
        .build();
```

### Ventajas logradas

- Mayor legibilidad al crear objetos.
- Separación clara entre obligatorios y opcionales.
- Facilita extender configuraciones sin romper llamadas existentes.

## Patrón Factory

### Problema que resuelve

Evita acoplar el código cliente a clases concretas cuando existen varias implementaciones de una misma interfaz.

### Implementación actual

Componentes:

- `BankAccount` (interfaz): define `supports(bankCode)` y `validate(cci)`.
- `BancoBCP` y `BancoInterbank`: implementaciones concretas.
- `CuentasBancoFactory`: registro central y selección por código de banco.
- `FactoryMain`: cliente que obtiene la implementación sin instanciar clases concretas directamente.

### Registro y selección

- Cada implementación se auto-registra en un bloque estático:
  - `CuentasBancoFactory.register(new BancoBCP())`
  - `CuentasBancoFactory.register(new BancoInterbank())`
- En `FactoryMain` se cargan explícitamente las clases con `Class.forName(...)`.
- Se extrae el código de banco desde el CCI (`substring(0, 3)`).
- La fábrica devuelve la implementación que soporta ese código.

### Ejemplo de uso

```java
String cci = "003123456789";
String bankCode = cci.substring(0, 3);

BankAccount account = CuentasBancoFactory.generate(bankCode);
account.validate(cci);
```

### Ventajas logradas

- Cliente desacoplado de clases concretas.
- Fácil agregar nuevos bancos (nueva clase + registro).
- Lógica de selección centralizada en la fábrica.

## Cómo ejecutar

### 1. Requisito de JDK

Este proyecto está configurado para Java 21 en `pom.xml`:

```xml
<maven.compiler.source>21</maven.compiler.source>
<maven.compiler.target>21</maven.compiler.target>
```

Si usas una versión menor, Maven fallará con error tipo `invalid target release: 21`.

### 2. Compilar

```bash
mvn clean package
```

### 3. Ejecutar ejemplos

Si estás usando IntelliJ, ejecuta directamente:

- `org.diegopacco.designpatterns.builder.BuilderMain`
- `org.diegopacco.designpatterns.factory.FactoryMain`

## Estado actual del avance

Hasta el momento se ha desarrollado:

- Implementación del patrón `Builder` para configuración de computadoras.
- Implementación del patrón `Factory` para validación por banco según código CCI.
- Ejemplos funcionales separados por patrón (`BuilderMain` y `FactoryMain`).