# Patrones de Diseño en Java: Builder, Factory y Prototype

Proyecto de práctica en Java donde se implementan, hasta el momento, tres patrones creacionales:

- `Builder`
- `Factory`
- `Prototype`

## Objetivo

Documentar y demostrar cómo aplicar patrones de diseño para:

- Construir objetos complejos de forma legible y segura (`Builder`).
- Desacoplar la selección/creación de implementaciones concretas (`Factory`).
- Crear nuevos objetos a partir de clones de prototipos preconfigurados (`Prototype`).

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
    ├── factory
    │   ├── BankAccount.java
    │   ├── CuentasBancoFactory.java
    │   ├── FactoryMain.java
    │   └── BankImpl
    │       ├── BancoBCP.java
    │       └── BancoInterbank.java
    └── prototype
        ├── application/service/ReporteService.java
        ├── config/PrototypeLoader.java
        ├── domain/model
        │   ├── ReporteBase.java
        │   ├── ReporteConflictoSocial.java
        │   └── ReporteRiesgo.java
        ├── domain/prototype/IPrototype.java
        ├── infrastructure/registry/ReportePrototypeRegistry.java
        └── presentation/ProgramaPrincipal.java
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

## Patrón Prototype

### Problema que resuelve

Cuando se necesitan crear objetos similares con una configuración base, el patrón evita repetir lógica de inicialización y delega la creación en clonación.

### Implementación actual

Componentes:

- `IPrototype<T>`: contrato con método `clonar()`.
- `ReporteBase`: clase abstracta con atributos comunes y constructor de copia.
- `ReporteConflictoSocial` y `ReporteRiesgo`: prototipos concretos que implementan clonación.
- `ReportePrototypeRegistry`: registro de prototipos por clave y entrega de clones.
- `PrototypeLoader`: inicializa y registra los prototipos base.
- `ReporteService`: solicita clones al registry.
- `ProgramaPrincipal`: flujo de ejecución del caso de uso.

### Flujo de clonación

1. `PrototypeLoader.cargarPrototipos()` crea y registra prototipos base (`conflicto`, `riesgo`).
2. El cliente pide un tipo de reporte mediante `ReporteService`.
3. `ReportePrototypeRegistry.obtener(tipo)` devuelve `prototipos.get(tipo).clonar()`.
4. Se obtiene una nueva instancia del reporte con la configuración base copiada.

### Ejemplo de uso

```java
PrototypeLoader.cargarPrototipos();

ReporteService service = new ReporteService();
ReporteBase reporte = service.crearReporte("conflicto");
reporte.mostrar();
```

### Ventajas logradas

- Reducción de lógica repetida al crear reportes similares.
- Punto central para administrar prototipos disponibles.
- Extensible: agregar un tipo nuevo requiere nuevo prototipo + registro.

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
- `org.diegopacco.designpatterns.prototype.presentation.ProgramaPrincipal`

## Estado actual del avance

Hasta el momento se ha desarrollado:

- Implementación del patrón `Builder` para configuración de computadoras.
- Implementación del patrón `Factory` para validación por banco según código CCI.
- Implementación del patrón `Prototype` para clonación de reportes preconfigurados.
- Ejemplos funcionales separados por patrón (`BuilderMain`, `FactoryMain` y `ProgramaPrincipal`).
