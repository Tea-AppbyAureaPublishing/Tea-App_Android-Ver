# Valoracion
## Ordenación carpetas
La ordenación que usais difiere mucho de una ideal para gestionar proyectos. Mete
Mirad en https://educacionadistancia.juntadeandalucia.es/centros/malaga/course/section.php?id=39103#module-336820

```
app/
├── src/
│   ├── main/
│   │   ├── AndroidManifest.xml
│   │   └── java/com/ejemplo/miapp/
│   │       ├── MainApplication.kt          <-- Define @HiltAndroidApp
│   │       ├── MainActivity.kt             <-- Punto de entrada, @AndroidEntryPoint
│   │       │
│   │       ├── core/                       <-- Código compartido global (no atado a una funcionalidad)
│   │       │   ├── data/                   <-- Repositorios compartidos y bases de datos (Room/DataStore)
│   │       │   │   ├── local/
│   │       │   │   ├── remote/             <-- Configuración global de Retrofit / Ktor
│   │       │   │   └── repository/
│   │       │   │
│   │       │   ├── di/                     <-- Módulos de Hilt para dependencias de infraestructura global
│   │       │   │   ├── DatabaseModule.kt
│   │       │   │   └── NetworkModule.kt
│   │       │   │
│   │       │   ├── navigation/             <-- Configuración y grafos de navegación global
│   │       │   │   ├── AppNavHost.kt       <-- Contiene el NavHost principal
│   │       │   │   └── Routes.kt           <-- Objetos @Serializable para la navegación Type-Safe
│   │       │   │
│   │       │   └── ui/                     <-- Diseño del sistema y componentes reutilizables
│   │       │       ├── theme/              <-- Color.kt, Type.kt, Theme.kt
│   │       │       └── components/         <-- Botones, barras de carga comunes, etc.
│   │       │
│   │       └── features/                   <-- Directorio de funcionalidades (Feature-driven)
│   │           ├── auth/                   <-- Ejemplo de Feature: Autenticación
│   │           │   ├── data/               <-- Lógica de datos específica de auth
│   │           │   ├── di/                 <-- Módulo Hilt específico de auth (si requiere)
│   │           │   ├── domain/             <-- Casos de uso o modelos específicos
│   │           │   └── presentation/       <-- Capa de interfaz de usuario de auth
│   │           │       ├── LoginScreen.kt  <-- Composable de la pantalla de login
│   │           │       └── LoginViewModel.kt <-- @HiltViewModel con estado de la pantalla
│   │           │
│   │           └── home/                   <-- Ejemplo de Feature: Pantalla principal
│   │               ├── data/
│   │               ├── domain/
│   │               └── presentation/
│   │                   ├── HomeScreen.kt
│   │                   └── HomeViewModel.kt
│   │
│   └── test/                               <-- Pruebas unitarias locales (ViewModels, Repositorios)
│   └── androidTest/                        <-- Pruebas instrumentadas (UI, Navegación con Hilt)
```
