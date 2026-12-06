# Cómo obtener el .jar (sin instalar nada)

1. Creá una cuenta gratis en github.com y un repositorio nuevo.
2. Subí todo el contenido de esta carpeta (incluida la carpeta oculta `.github`).
3. Entrá a la pestaña **Actions**, esperá a que termine "build" (unos minutos).
4. Abrí esa ejecución, bajá **forja-arcana-jar** y descomprimí: adentro está `forja-arcana-1.0.0.jar`.
5. Copialo a la carpeta `mods` de tu instalación de Minecraft 26.3 con Fabric Loader 0.19.5+,
   junto con Fabric API 0.161.0+26.3 (descargalo de Modrinth). Necesitás Java 25.

# Alternativa local
Instalá Java 25 y Gradle 9.6.0, y ejecutá `gradle build` en esta carpeta. El jar queda en `build/libs/`.
