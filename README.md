# Sistema de Gestión de Fauna (`ParqueFauna`)

## Descripción
Aplicación de consola en Java orientada a objetos para administrar y analizar un catálogo de animales agrupados por taxonomía (`Ave`, `Mamifero`, `Pez`, `Reptil`, `Invertebrado`) bajo la clase abstracta `Animal`, combinada con interfaces de comportamiento (`Volador`, `Caminante`, `Correrdor`, `Nadador`, `Trepador`, `Buceador`). Permite ejecutar acciones dinámicas según las capacidades de cada animal, duplicar registros asignando nuevos IDs, filtrar especies con múltiples capacidades y consultar estadísticas generales.

## Compilación

Desde la raíz del proyecto (donde se encuentra la carpeta `src/`), compila todos los archivos `.java` hacia un directorio de salida (por ejemplo, `bin/`):

```bash
mkdir -p bin
javac -encoding UTF-8 -d bin $(find src -name "*.java")
