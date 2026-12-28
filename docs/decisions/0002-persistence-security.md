# ADR 0002: Persistencia local cifrada

- **Estado:** aceptada para la base inicial.
- **Decisión:** Room 3.0.3 con SQLCipher for Android 4.18.0.
- **Clave:** generar una clave aleatoria de base de datos y protegerla con AES-GCM y Android Keystore. No almacenar claves en texto plano, preferencias ni código.
- **ABI:** SQLCipher for Android declara soporte para `armeabi-v7a`, además de ARM64 y x86.
- **Migraciones:** versionar esquemas Room desde el primer modelo y no permitir destrucción automática de datos.
- **Respaldo:** diseñar un formato portátil cifrado separado de la clave local.
- **Motivo:** mantener datos empresariales locales protegidos y permitir compatibilidad con equipos ARM de 32 bits.
