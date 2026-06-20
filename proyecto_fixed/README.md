# AutomatizacionInternet

Proyecto de automatización con **Serenity BDD + Screenplay + Cucumber + Gherkin**
Misma estructura de AutomatizacionDispatch.
Página de prueba: **https://the-internet.herokuapp.com** (siempre disponible, no requiere instalación local)

---

## Estructura del proyecto

```
src/
├── main/java/co/com/AutomatizacionInternet/
│   ├── abilities/              ← (disponible para habilidades personalizadas)
│   ├── interactions/           ← (disponible para interacciones atómicas)
│   ├── models/
│   │   └── CredencialesLogin   ← Datos del negocio (usuario, contraseña)
│   ├── questions/
│   │   ├── ElMensajeFlash      ← Leer mensaje flash de login
│   │   ├── ElValorDelCampo     ← Valor del campo input
│   │   ├── LaOpcionSeleccionada← Opción del dropdown
│   │   ├── ElEstadoDelCheckbox ← Estado de un checkbox
│   │   ├── ElTextoCargado      ← Texto cargado dinámicamente
│   │   └── ElResultadoDeLaAlerta← Resultado tras alerta JS
│   ├── tasks/
│   │   ├── AbrirPagina         ← Abrir la URL de la aplicación
│   │   ├── RealizarLogin       ← Ingresar credenciales y hacer clic
│   │   ├── CerrarSesion        ← Clic en Logout
│   │   ├── NavegarA            ← Ir a secciones (inputs, dropdown, etc.)
│   │   ├── CompletarFormulario ← Escribir en el campo numérico
│   │   ├── SeleccionarOpcion   ← Elegir opción del dropdown
│   │   ├── ManejarCheckboxes   ← Marcar / desmarcar checkboxes
│   │   ├── EsperarCargaDinamica← Clic Start + esperar resultado
│   │   └── AceptarAlerta       ← Disparar y aceptar alerta JS
│   ├── userinterfaces/
│   │   ├── LoginPage           ← Locators de la pantalla de login
│   │   └── FormulariosPage     ← Locators de inputs, dropdown, checkboxes, alertas
│   └── utils/hooks/
│       └── PreparacionEscenario← @Before: setTheStage + theActorCalled
│
└── test/
    ├── java/co/com/AutomatizacionInternet/
    │   ├── runners/
    │   │   ├── TodosLosTestsRunner  ← ★ RUNNER MAESTRO (corre TODO junto)
    │   │   ├── loginRunner          ← Solo login
    │   │   ├── formulariosRunner    ← Solo formularios
    │   │   └── dinamicosRunner      ← Solo dinámicos y alertas
    │   └── stepsdefinitions/
    │       ├── loginsteps           ← Glue del feature login
    │       ├── formulariossteps     ← Glue del feature formularios
    │       └── dinamicossteps       ← Glue del feature dinamicos
    └── resources/features/
        ├── login.feature            ← Escenarios de login en español
        ├── formularios.feature      ← Escenarios de inputs, dropdown, checkboxes
        └── dinamicos.feature        ← Escenarios de carga dinámica y alertas
```

---

## Cómo ejecutar

### ★ Un solo Run — corre TODO junto
En IntelliJ: click derecho sobre `TodosLosTestsRunner` → **Run**

Con Gradle:
```bash
./gradlew test
```

### Ejecutar un módulo específico
Click derecho sobre el runner que quieras → **Run**
- `loginRunner`       → solo pruebas de login
- `formulariosRunner` → solo inputs, dropdown y checkboxes
- `dinamicosRunner`   → solo carga dinámica y alertas

---

## Requisitos

- Java 11+
- Gradle (incluido el wrapper `gradlew`)
- Google Chrome instalado
- ChromeDriver: **se descarga automáticamente** (WebDriverManager)
- Conexión a internet para acceder a the-internet.herokuapp.com

---

## Credenciales de la página de prueba

```
Usuario:    tomsmith
Contraseña: SuperSecretPassword!
```

## Reporte

Después de ejecutar, el reporte Serenity queda en:
```
target/site/serenity/index.html
```
