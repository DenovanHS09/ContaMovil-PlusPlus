# Prototipo de transporte LAN

Experimento descartable para comparar dos implementaciones del mismo contrato HTTP/JSON:

- Ktor 3.6.3 con motor Netty.
- Java 8 con el servidor HTTP incluido en el JDK.

## Alcance

- Operaciones sintéticas en memoria.
- GET /health.
- POST /v1/operations con encabezado Idempotency-Key.
- GET /v1/operations/{key}.
- Reintento idempotente y conflicto por reutilización de clave con contenido diferente.
- Pruebas automatizadas de contrato.

## Límites de seguridad

Este prototipo **no es código de producción**. No usa base de datos, no autentica usuarios, no cifra el transporte y pierde los registros al reiniciar. Por defecto escucha únicamente en 127.0.0.1. No debe exponerse a la LAN ni utilizar credenciales, datos empresariales o información personal.

Para una prueba de red aislada posterior se podrá configurar POC_HOST=0.0.0.0, exclusivamente con datos sintéticos y bajo las condiciones de seguridad documentadas en PLAN_RED_LOCAL.md. Antes de cualquier uso con información protegida se requerirán autenticación, TLS, controles de acceso, persistencia y revisión de seguridad.

## Compilar y probar

Desde la raíz del repositorio:

```bash
./gradlew -p poc/lan-transport test
```

El proyecto se compila con JDK 17 y genera bytecode JVM 8. Esto no demuestra compatibilidad con Windows 7 x86: la ejecución real en ese sistema y en la Toshiba NB305 queda pendiente de las pruebas de laboratorio.

## Ejecución

Ktor:

```bash
./gradlew -p poc/lan-transport :ktor-server:run
```

Java 8 HttpServer:

```bash
./gradlew -p poc/lan-transport :jdk-server:run
```

Ambos usan el puerto 8081 por defecto y permiten cambiarlo con POC_PORT. El host predeterminado es 127.0.0.1.
