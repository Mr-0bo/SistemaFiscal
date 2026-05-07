# Sistema de Gestión Fiscal SAT - Proyecto Integrador

Este repositorio contiene la implementación en Java de un sistema de gestión de accesos y auditoría fiscal, diseñado mediante una arquitectura de N-Capas. El proyecto unifica los requerimientos de tres enfoques analíticos distintos (Ingeniería de Información, Metodología de Yourdon y Metodología de Jackson) para resolver el problema de seguridad, validación y trazabilidad en los sistemas del Servicio de Administración Tributaria.

## Descripción General

El sistema simula el flujo completo de un usuario intentando acceder a recursos de información fiscal, desde la validación de sus roles y región, hasta el registro en bitácoras y la posterior generación estructurada de reportes.

El diseño se divide en tres módulos principales correspondientes a los requerimientos del proyecto:

1. **Modelado de Entidades (Exposición 1 - Ingeniería de Información):** Estructura orientada a objetos que define de forma clara a los `Usuarios`, `Roles`, `Permisos`, `Recursos` y `Regiones`. Maneja la complejidad de que un usuario posea múltiples roles o pertenezca a jurisdicciones específicas.
2. **Motor de Validación (Exposición 2 - Análisis Estructurado de Yourdon):** Un flujo de procesos (`ValidadorAcceso`) que filtra cada intento de acceso. Verifica estado de cuenta, permisos del rol, correspondencia regional e intervención de supervisores para acciones críticas.
3. **Procesamiento de Logs (Exposición 3 - Metodología de Jackson):** Un motor de auditoría (`ProcesadorLogs`) que recibe ráfagas continuas de eventos de acceso (tanto exitosos como rechazados) y procesa esta colección de datos para generar reportes analíticos estructurados.

## Estructura del Proyecto

```text
src/
└── com/
    └── sat/
        ├── model/          # Entidades fundamentales (Usuarios, Roles, Recursos)
        ├── service/        # Lógica de negocio y reglas de validación de acceso
        ├── audit/          # Registro de eventos y generación de reportes estructurados
        └── main/           # Punto de entrada y simulación del sistema
```

## Requisitos Previos

* **Java Development Kit (JDK):** Versión 8 o superior.
* Un IDE de Java (IntelliJ IDEA, Eclipse, NetBeans) o terminal para compilación manual.

## Instrucciones de Ejecución

1. Clona o descarga el código fuente de este repositorio.
2. Asegúrate de mantener la estructura de paquetes (`com.sat.*`).
3. Compila todos los archivos `.java` dentro de la carpeta `src`.
4. Ejecuta la clase principal `SistemaPrincipal.java` ubicada en `com.sat.main`.

**Ejemplo de salida esperada en consola:**
```text
Ejecutando simulacion de accesos...
---------- REPORTE ESTRUCTURADO DE AUDITORIA ----------
Total de eventos procesados: 4
Accesos Exitosos: 2
Accesos Denegados: 2
Actividad por ID de Usuario:
 > Usuario M-001: 4 acciones
-------------------------------------------------------
```

## 👨‍💻 Autor

**Mario García Bonal**
*Universidad del Pedregal (UdelP)*