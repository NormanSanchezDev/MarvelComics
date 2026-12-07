<div align="center">

<img src="docs/images/readme-banner.png" alt="Marvel Comics: pantallas de Personajes, Home y Películas sobre fondo oscuro con la paleta de la app" width="100%"/>

# Marvel Comics

**Cómics, personajes, películas y series de Marvel en una app Android nativa.**

![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-BOM%202026.12-4285F4?logo=jetpackcompose&logoColor=white)
![Material 3](https://img.shields.io/badge/Material%203-1.5-E62429)
![minSdk](https://img.shields.io/badge/minSdk-35-3DDC84?logo=android&logoColor=white)
![Arquitectura](https://img.shields.io/badge/arquitectura-MVI%20%2B%20Clean-FFD969)

</div>

---

<img src="/evidence/marvel-demo-optimized.gif" alt="Demo de la app" width="100%" />

## Qué es

Marvel Comics reúne en un solo sitio el universo Marvel: el catálogo de personajes con sus estadísticas de poder, la línea temporal del cine (MCU), las series y los cómics más visitados. La app usa solo tema oscuro, con el rojo Marvel como color principal y el dorado de cómic para los acentos.

> **Estado:** en desarrollo. Personajes ya consume datos reales con caché local. Home y Películas usan datos de ejemplo. Series y Más son pantallas base.

## Pantallas

| Pantalla             | Qué muestra                                                                                                        | Datos      |
|----------------------|--------------------------------------------------------------------------------------------------------------------|------------|
| **Welcome**          | Portada con logo, lema y botón *Get Started*.                                                                      | Estáticos  |
| **Home**             | Cabecera de cómic, carrusel de películas recomendadas, banner del orden del MCU y ranking de cómics más visitados. | Mocks      |
| **Characters**       | Roster paginado con búsqueda por nombre y aviso cuando se muestra la copia guardada.                               | API + Room |
| **Character detail** | Estadísticas de poder, biografía, apariencia, trabajo y conexiones.                                                | API + Room |
| **Movies**           | Carrusel a pantalla completa con parallax, fase, botón de reproducir y detalles de cada película.                  | Mocks      |
| **Series / More**    | Cabecera con imagen y textos de sección.                                                                           | Estáticos  |

La navegación principal es una barra flotante roja con cinco pestañas: Home, Characters, Movies, Series y More.

## Arquitectura

El proyecto está dividido en módulos Gradle con dependencias en una sola dirección:

```mermaid
graph TD
    app --> MC-Presentation
    app --> MC-Data
    app --> MC-Navigation
    app --> MC-DesignSystem
    app --> MC-Domain
    MC-Presentation --> MC-DesignSystem
    MC-Presentation --> MC-Navigation
    MC-Presentation --> MC-Core
    MC-Presentation --> MC-Domain
    MC-Data --> MC-Domain
```

| Módulo            | Responsabilidad                                                                         |
|-------------------|-----------------------------------------------------------------------------------------|
| `app`             | `MainActivity` y `MarvelApplication`. Activa edge-to-edge y aplica `MarvelComicsTheme`. |
| `MC-Presentation` | Pantallas, ViewModels y módulos Hilt de presentación.                                   |
| `MC-Domain`       | Modelos de negocio y contrato `CharactersRepository`.                                   |
| `MC-Data`         | Repositorio con Retrofit y Room.                                                        |
| `MC-Navigation`   | `MCNavHost`, `MCNavigator` y registro de entradas sobre Navigation 3.                   |
| `MC-DesignSystem` | Tema, tokens, tipografía, animaciones y componentes `MC*`.                              |
| `MC-Core`         | Contrato MVI genérico, `UseCase`, `ViewState` y `Localizable`.                          |

### Patrón MVI por feature

Cada pantalla de `MC-Presentation/features/` sigue la misma estructura:

| Archivo         | Rol                                                                                             |
|-----------------|-------------------------------------------------------------------------------------------------|
| `*Contract.kt`  | `State`, `Event` y `Effect` de la pantalla.                                                     |
| `*Provider.kt`  | Construye los modelos de UI (`MCTextModel`, `MCImageModel`, …) a partir de los datos.           |
| `*ViewModel.kt` | Implementa `MVI<STATE, EFFECT, EVENT>`: expone `state` como `StateFlow` y `effect` como `Flow`. |
| `*Route.kt`     | Conecta el ViewModel con la pantalla y procesa los efectos.                                     |
| `*Screen.kt`    | Composable sin estado que solo pinta el `State` y emite eventos.                                |

```kotlin
interface MVI<STATE, EFFECT, EVENT> : MVIContractEvent<EVENT> {
    val state: StateFlow<STATE>
    val effect: Flow<EFFECT>
}
```

### Datos de personajes

`CachedCharactersRepository` descarga el catálogo de [Superhero API](https://akabab.github.io/superhero-api/api/) y lo guarda en Room (`characters.db`). La UI siempre lee de la base local.

- Revisa el catálogo como máximo una vez cada 30 días.
- Envía `If-None-Match` con el último `ETag`. Si el servidor responde `304`, conserva los datos.
- Si la descarga falla, espera 15 minutos antes de reintentar solo, salvo que el usuario pulse *Retry*.
- Si ya hay datos guardados, los muestra con un aviso en vez de una pantalla de error.

## Design system

Todo lo visual vive en `MC-DesignSystem` y se usa a través de componentes con prefijo `MC`.

### Paleta

| Token            | Color                                                              | Uso                                            |
|------------------|--------------------------------------------------------------------|------------------------------------------------|
| `MarvelRed`      | ![#E62429](https://placehold.co/14x14/E62429/E62429.png) `#E62429` | Color primario, barra de navegación y botones. |
| `ComicGold`      | ![#FFD969](https://placehold.co/14x14/FFD969/FFD969.png) `#FFD969` | Eyebrows, etiquetas y banners destacados.      |
| `HeroBlueLight`  | ![#90CAF9](https://placehold.co/14x14/90CAF9/90CAF9.png) `#90CAF9` | Color terciario.                               |
| `DarkBackground` | ![#101114](https://placehold.co/14x14/101114/101114.png) `#101114` | Fondo de la app y de la ventana.               |
| `DarkSurface`    | ![#181A1F](https://placehold.co/14x14/181A1F/181A1F.png) `#181A1F` | Tarjetas y superficies.                        |
| `DarkOnSurface`  | ![#F2F2F5](https://placehold.co/14x14/F2F2F5/F2F2F5.png) `#F2F2F5` | Texto principal.                               |

`MarvelComicsTheme` aplica siempre el esquema oscuro, sin color dinámico y sin depender del modo del sistema. El tema XML hereda de `Theme.Material.NoActionBar` con fondo `#101114` para evitar el destello blanco al abrir.

### Tipografía

- **Marvel** (`marvel_font.otf`) para títulos y encabezados.
- **Inter** (9 pesos) para texto, tarjetas y etiquetas.

`MarvelTypography` define los 15 estilos de Material 3.

### Componentes

| Grupo         | Componentes                                                               |
|---------------|---------------------------------------------------------------------------|
| Texto y marca | `MCText`, `MCLogo`, `MCTag`, `MCTooltip`                                  |
| Acciones      | `MCButton`, `MCIconButton`, `MCSearchField`                               |
| Contenido     | `MCCard`, `MCInfoCard`, `MCPortraitCard`, `MCRankedItem`, `MCComicBanner` |
| Imágenes      | `MCImage`, `MCRemoteImage` (Coil 3), `MCBackground`                       |
| Carruseles    | `MCCarousel`, `MCFeatureCarousel`                                         |
| Progreso      | `MCLoading`, `MCStatBar`                                                  |
| Navegación    | `MCNavigationBar`, `MCNavigationScaffold`                                 |
| Movimiento    | `MCEntrance`, `MCMotion`                                                  |

Los componentes reciben un modelo inmutable:

```kotlin
MCText(
    model = MCTextModel(
        text = "Most visited comics",
        type = MCTextType.TITLE_MEDIUM,
        isBold = true,
    )
)
```

## Stack

| Área         | Librería                         | Versión                 |
|--------------|----------------------------------|-------------------------|
| Lenguaje     | Kotlin                           | 2.5.0                   |
| UI           | Jetpack Compose BOM · Material 3 | 2026.12.00 · 1.5.0-rc01 |
| Navegación   | Navigation 3                     | 1.2.2                   |
| Inyección    | Hilt                             | 2.61                    |
| Red          | Retrofit                         | 2.9.0                   |
| Persistencia | Room                             | 2.8.5                   |
| Imágenes     | Coil 3                           | 3.6.3                   |
| Animaciones  | Lottie Compose                   | 6.7.1                   |
| Asincronía   | Coroutines                       | 1.11.0                  |
| Build        | Android Gradle Plugin · KSP      | 9.2.1 · 2.3.12          |

## Cómo ejecutarlo

**Requisitos:** Android Studio compatible con AGP 9.2, JDK 11 o superior y el SDK de Android 37.1 instalado. La app necesita un dispositivo o emulador con Android 15 (API 35) o superior.

```bash
git clone <url-del-repo>
cd MarvelComics

./gradlew assembleDevDebug
./gradlew installDevDebug
./gradlew testDevDebugUnitTest
./gradlew assembleProdRelease
```

No hace falta ninguna API key: Superhero API es pública.

### Variantes y seguridad

- **Flavors** `dev` y `prod` en la dimensión `version`, declarados en todos los módulos por los plugins de convención de `build-logic/`. Si eliges `devDebug` en `:app`, cada librería usa su variante `devDebug`.
- **Release** con R8: reduce, optimiza y ofusca el código, y elimina recursos sin uso. Las reglas están en `app/src/main/keepRules/rules.keep`.
- **Lista blanca de red**: `network_security_config.xml` prohíbe el tráfico en claro, y `AllowedHostsInterceptor` rechaza cualquier host fuera de `akabab.github.io` y `cdn.jsdelivr.net`. Retrofit y Coil comparten ese `OkHttpClient`.

## Estructura

```text
MarvelComics/
├── app/                 Activity, Application y tema XML
├── MC-Core/             Contrato MVI y utilidades compartidas
├── MC-Data/             Retrofit + Room para personajes
├── MC-DesignSystem/     Tema, tokens, fuentes y componentes MC*
├── MC-Domain/           Modelos y repositorios
├── MC-Navigation/       Host y navegador sobre Navigation 3
├── MC-Presentation/     Features: welcome, home, characters, movies, series, more
└── docs/images/         Recursos del README
```

## Créditos

- Datos de personajes: [akabab/superhero-api](https://github.com/akabab/superhero-api).
- Marvel y sus personajes son marcas de Marvel Entertainment, LLC. Este es un proyecto personal sin fines comerciales y sin relación con Marvel.

---

<div align="center">

<br />

<h3>KEEP IT SIMPLE.<br />BUT SIGNIFICANT.</h3>

<sub>SOFTWARE ENGINEERING · ARCHITECTURE · CRAFTSMANSHIP</sub>

<br /><br />

<strong>Norman Sánchez</strong><br />
<sub>Senior Mobile Engineer · Android &amp; iOS</sub>

<br /><br />

<a href="https://github.com/NormanSanchezDev"><img src="https://img.shields.io/badge/GitHub-NormanSanchezDev-101114?logo=github&amp;logoColor=white" alt="Perfil de GitHub de Norman Sánchez" /></a>

<br /><br />

<sub>Hecho con Kotlin y Jetpack Compose · © 2026 Norman Sánchez · Todos los derechos reservados</sub>

<br /><br />

<a href="#marvel-comics"><sub>↑ Volver arriba</sub></a>

</div>
