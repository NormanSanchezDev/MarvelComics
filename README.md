# Marvel Comics

Aplicación Android para consultar cómics, series y personajes de Marvel, escrita en Kotlin con Jetpack Compose.

> **Estado:** en desarrollo inicial. La estructura de módulos y el design system están definidos; las pantallas y la capa de datos aún no están implementadas.

## Requisitos

| Herramienta | Versión |
|---|---|
| Android Studio | compatible con AGP 9.2 |
| JDK | 11 o superior |
| Android Gradle Plugin | 9.2.1 |
| Kotlin | 2.5.0 |
| Compose BOM | 2026.12.00 |
| minSdk | 35 |
| targetSdk | 36 |

## Módulos

| Módulo | Descripción | Estado |
|---|---|---|
| `app` | Punto de entrada: `MainActivity` y `MarvelApplication`. Aplica `MarvelComicsTheme`. | Base creada |
| `MC-DesignSystem` | Tema, paleta de colores, tipografía y componentes reutilizables. | En uso |
| `MC-Presentation` | Pantallas y ViewModels. | Pendiente |
| `MC-Domain` | Modelos de negocio y casos de uso. | Pendiente |
| `MC-Data` | Repositorios y fuentes de datos. | Pendiente |
| `MC-Navigation` | Rutas y grafo de navegación. | Pendiente |
| `MC-Core` | Utilidades compartidas entre módulos. | Pendiente |

## Design system

Ubicado en `MC-DesignSystem/src/main/java/dev/normansanchez/mc_designsystem`.

### Tema

`MarvelComicsTheme` define los esquemas de color claro y oscuro sobre Material 3:

- **Primario:** rojo Marvel (`#E62429`)
- **Secundario:** azul (`#1565C0`)
- **Terciario:** dorado (`#F5C518`)

Por defecto usa color dinámico del sistema (`dynamicColor = true`). Para aplicar la paleta propia:

```kotlin
MarvelComicsTheme(dynamicColor = false) {
    Content()
}
```

### Tipografía

`MarvelTypography` usa dos familias:

- **Marvel** para títulos, encabezados y etiquetas destacadas.
- **Inter** para cuerpo de texto, títulos de tarjeta y etiquetas secundarias.

Incluye los 15 estilos de Material 3 (`display`, `headline`, `title`, `body` y `label`, cada uno en `Large`, `Medium` y `Small`).

### Componentes

**`MCText`**: texto que toma estilo y color del tema activo.

```kotlin
MCText(
    model = MCTextModel(
        text = "Cómics destacados",
        type = MCTextType.HEADLINE_MEDIUM,
        color = MCTextColor.PRIMARY,
    )
)
```

| Parámetro | Tipo | Valor por defecto |
|---|---|---|
| `text` | `String` | requerido |
| `type` | `MCTextType` | `BODY_MEDIUM` |
| `color` | `MCTextColor` | `DEFAULT` |
| `maxLines` | `Int` | sin límite |
| `textAlign` | `TextAlign?` | `null` |

### Previews

Las anotaciones `@LightPreview` y `@DarkPreview` envuelven el contenido en `MarvelComicsTheme` para revisar cada componente en ambos modos desde Android Studio.

## Compilación

```bash
./gradlew assembleDebug
```

Instalar en un dispositivo o emulador conectado:

```bash
./gradlew installDebug
```

Ejecutar pruebas unitarias:

```bash
./gradlew test
```

## Dependencias principales

- Jetpack Compose y Material 3
- Material Icons Extended
- Lottie Compose
- Hilt (declarado, pendiente de configurar)

## Aviso legal

Marvel y sus personajes son marcas registradas de Marvel Entertainment, LLC. Este proyecto no está afiliado ni respaldado por Marvel.
