# 🌍 Wildlands Mod — Fabric 1.21.1

Mod de Fabric para Minecraft Java que añade **5 biomas nuevos**, **4 estructuras** y **10 logros** únicos al mundo.

---

## 📦 Contenido

### 🌿 Biomas
| Bioma | Descripción | Clima |
|-------|-------------|-------|
| **Tierras Altas del Bosque Carmesí** | Bosque rojizo con niebla densa y criaturas salvajes | Templado |
| **Llanuras de Cristal** | Praderas brillantes con espiras de amatista | Frío |
| **Pantano Espectral** | Pantano misterioso con partículas flotantes | Húmedo |
| **Desierto de Obsidiana** | Desierto volcánico extremadamente caluroso | Árido |
| **Tundra Eterna** | Tundra helada con pinos nevados | Polar |

### 🏛️ Estructuras
- **Ruinas del Antiguo Reino** — Aparece en el Bosque Carmesí
- **Torre del Hechicero Oscuro** — Aparece en el Desierto de Obsidiana
- **Templo Cristalino** — Aparece en las Llanuras de Cristal
- **Aldea Espectral** — Aparece en el Pantano Espectral

### 🏆 Logros (10 en total)
- Descubrir cada bioma (5 logros)
- Encontrar cada estructura (3 logros)
- **Maestro Explorador** — Visita los 5 biomas (recompensa: 500 XP) [Challenge]

---

## 🛠️ Compilación

### Requisitos previos
- **Java 21** (JDK)
- **Git**
- Conexión a internet (para descargar Gradle y dependencias)

### Pasos

```bash
# 1. Clona / descarga el proyecto
cd wildlands-mod

# 2. Genera los sources de Minecraft (solo la primera vez)
./gradlew genSources

# 3. Compila el mod
./gradlew build

# 4. El .jar resultante estará en:
#    build/libs/wildlands-1.0.0.jar
```

> En Windows usar `gradlew.bat` en lugar de `./gradlew`

### Instalación en Minecraft
1. Instala [Fabric Loader 0.16.0+](https://fabricmc.net/use/installer/) para Minecraft 1.21.1
2. Descarga [Fabric API 0.102.0](https://modrinth.com/mod/fabric-api)
3. Copia `wildlands-1.0.0.jar` y `fabric-api-*.jar` a la carpeta `.minecraft/mods/`
4. ¡Listo! Crea un mundo nuevo para ver los biomas generarse

---

## 📁 Estructura del Proyecto

```
wildlands-mod/
├── build.gradle
├── gradle.properties
├── settings.gradle
└── src/main/
    ├── java/com/wildlands/mod/
    │   ├── WildlandsMod.java              ← Clase principal
    │   ├── init/
    │   │   ├── WildlandsBiomes.java       ← Registro de biomas
    │   │   ├── WildlandsStructures.java   ← Registro de estructuras
    │   │   └── WildlandsAdvancements.java ← Registro de logros
    │   └── world/
    │       └── WildlandsBiomeInjector.java ← Inyección en worldgen
    └── resources/
        ├── fabric.mod.json
        ├── assets/wildlands/lang/
        │   ├── en_us.json
        │   └── es_es.json
        └── data/wildlands/
            ├── advancements/              ← 10 logros en JSON
            └── worldgen/biome/            ← 5 biomas en JSON
```

---

## 🔧 Notas para desarrolladores

- Los biomas se inyectan via `OverworldBiomes` de Fabric API
- Los logros se definen completamente en JSON (sin código extra)
- Las estructuras requieren archivos `.nbt` adicionales para el layout físico
- Para añadir estructuras con layout real, genera los NBT con Structure Blocks en el juego

---

## 📜 Licencia
MIT — Libre para usar y modificar
