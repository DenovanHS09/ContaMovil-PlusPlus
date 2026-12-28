# ContaMovil ++

Aplicación de contabilidad y gestión empresarial para Android, diseñada para trabajar localmente y sin conexión.

> **Estado:** etapa inicial de desarrollo. Esta base todavía no es una aplicación lista para uso productivo.

## Objetivos del proyecto

- Contabilidad General como núcleo del sistema.
- Facturación, inventarios, caja y bancos, cobros y pagos, gastos y activos fijos como módulos operativos.
- Integración de operaciones con trazabilidad, idempotencia y consistencia transaccional.
- Persistencia local cifrada y respaldos seguros.
- Arquitectura modular preparada para una futura expansión a Windows, sin desarrollar esa plataforma en esta etapa.
- Compatibilidad con dispositivos Android ARM de 32 bits, incluido `armeabi-v7a`.

No se contempla un módulo de Compras ni se requiere una cuenta en la nube para utilizar la aplicación.

## Base técnica inicial

| Componente | Versión |
|---|---:|
| Android Gradle Plugin | 9.3.1 |
| Gradle Wrapper | 9.7.0 |
| Kotlin | 2.4.21 |
| KSP | 2.3.16 |
| JDK | 17 |
| Compile SDK | 37.1 |
| Min SDK | 24 |
| Room | 3.0.3 |
| SQLCipher for Android | 4.18.0 |
| Compose BOM | 2026.12.00 |

Las versiones están centralizadas en `gradle/libs.versions.toml`. Las compilaciones deben ejecutarse mediante el Gradle Wrapper incluido en el repositorio.

## Compilar

Requisitos: JDK 17 y Android SDK con plataforma 37.1.

En Linux/macOS:

```bash
./gradlew :app:assembleDebug
```

En Windows:

```bat
gradlew.bat :app:assembleDebug
```

Ejecutar pruebas:

```bash
./gradlew :app:testDebugUnitTest :core:domain:test
```

## Diseño visual

Material You (Material 3) es la base de diseño. Android 12+ aprovecha colores dinámicos del sistema; versiones anteriores utilizan la paleta Quantum. Tabler Icons es la familia de iconos estándar. La interfaz prioriza ligereza, compacidad, accesibilidad y fluidez.

## Arquitectura

Consulta [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) y los registros de decisiones en [docs/decisions](docs/decisions).

## Licencia

MIT. Consulta [LICENSE](LICENSE).
