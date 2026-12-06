# Forja Arcana (Fabric, Minecraft 26.3)

Mod de ejemplo con: lingote arcano, set de armadura (4 piezas), espada, pico, hacha, pala y azada,
2 encantamientos (Filo ardiente, Vigor arcano) y poderes (activo en la espada, pasivos por pieza y bonus de set).

## Requisitos
- Java 25, Gradle 9.6.0, Loom 1.17, Fabric Loader 0.19.5, Fabric API 0.161.0+26.3

## Cómo usarlo
1. Copiá `src/`, `build.gradle`, `gradle.properties` y `settings.gradle` sobre un proyecto creado con el
   Fabric Example Mod oficial para 26.3 (así tenés el wrapper de Gradle).
2. `./gradlew build` y `./gradlew runClient`.
3. Si algún import no compila, dejá que el IDE lo corrija: los paquetes se tomaron de la documentación 26.2/26.3 de Fabric.

## Poderes
- Espada arcana: clic derecho = Velocidad III + Fuerza II por 5 s (20 s de enfriamiento).
- Casco: visión nocturna. Pantalones: velocidad I. Botas: salto II.
- Set completo: Resistencia I + Regeneración I.

## Pendiente
Las texturas son placeholders de colores: reemplazalas en `assets/forja_arcana/textures/`.
