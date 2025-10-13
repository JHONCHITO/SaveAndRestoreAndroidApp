# Ejercicio 2.02 – Guardar y restaurar estado de una Activity

Uso de callbacks del ciclo de vida + persistencia sencilla del estado de UI.

## Video explicativo (≤ 5 min)
[Ver video](https://youtu.be/-xWac9c66z4)


## Descripción
- Manejo de `onSaveInstanceState` / `onRestoreInstanceState` (o `rememberSaveable` en Compose) para conservar datos básicos ante recreación (rotación, low-memory, etc.).

## Requisitos
- Android Studio, JDK 17, API 34

## Cómo ejecutar
1. Clona, abre y ejecuta.
2. Cambia la orientación y verifica la preservación de datos.

## Estructura
- `MainActivity.kt`
- `strings.xml`
