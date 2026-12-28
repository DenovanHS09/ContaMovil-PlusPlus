# ADR 0001: Plataforma y cadena de compilación

- **Estado:** aceptada para la base inicial.
- **Decisión:** Android es la única plataforma objetivo de esta etapa.
- **Cadena:** Android Gradle Plugin 9.3.1, Gradle Wrapper 9.7.0, Kotlin Gradle Plugin 2.4.21, KSP 2.3.16 y JDK 17. Como AGP 9 incorpora Kotlin integrado, KGP y KSP se fijan explícitamente en el classpath de construcción según la guía oficial de AGP.
- **Compatibilidad:** minSdk 23 y compilación con Android API 37.1 (minor API 1). Se mantiene el empaquetado de las ABI que publican las dependencias nativas, incluida `armeabi-v7a`.
- **Reproducibilidad:** el Wrapper se versiona completo, con scripts POSIX/Windows, JAR, distribución fijada y checksum SHA-256. CI ejecuta exclusivamente el Wrapper.
- **Motivo:** fijar una combinación de versiones compatible reduce migraciones y evita depender de Gradle instalado globalmente.
- **Revisión:** actualizar versiones mediante cambios explícitos y validación de CI.
