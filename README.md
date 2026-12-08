# Sistema de Gestión de Fauna (`ParqueFauna`)

## Descripción
Aplicación de consola en Java orientada a objetos para administrar y analizar un catálogo de animales agrupados por taxonomía (`Ave`, `Mamifero`, `Pez`, `Reptil`, `Invertebrado`) bajo la clase abstracta `Animal`, combinada con interfaces de comportamiento (`Volador`, `Caminante`, `Correrdor`, `Nadador`, `Trepador`, `Buceador`). Permite ejecutar acciones dinámicas según las capacidades de cada animal, duplicar registros asignando nuevos IDs, filtrar especies con múltiples capacidades y consultar estadísticas generales.

## Compilación

Desde la raíz del proyecto (donde se encuentra la carpeta `src/`), compila todos los archivos `.java` hacia un directorio de salida (por ejemplo, `bin/`):

```bash
mkdir -p bin
javac -encoding UTF-8 -d bin $(find src -name "*.java")
```

## Preguntas y Respuestas

### 1. ¿Qué ventajas proporciona la herencia multinivel?
La herencia multinivel (`Animal` $\rightarrow$ Subclase taxonómica como `Ave` o `Mamifero` $\rightarrow$ Especie concreta como `Pato` o `Perro`) ofrece varias ventajas en el diseño orientado a objetos:
* **Reutilización escalonada de código:** Los atributos y comportamientos comunes a todos los animales se centralizan en `Animal`, mientras que los rasgos compartidos por un grupo taxonómico viven en su clase intermedia sin repetirse en cada especie.
* **Organización jerárquica clara:** Refleja la clasificación biológica y facilita ubicar y mantener las clases dentro de paquetes (`Padre`, `Subclases`, `clases/*`).
* **Polimorfismo en distintos niveles:** Permite tratar un mismo objeto como especie concreta, como subclase taxonómica o como `Animal` según lo que requiera cada método.

### 2. ¿Por qué las capacidades son interfaces?
Porque las habilidades de acción o desplazamiento (`Volador`, `Nadador`, `Caminante`, `Correrdor`, `Trepador`, `Buceador`) son **transversales a la taxonomía**:
* Un mamífero puede volar (`Murcielago`), un ave puede no volar y sí nadar (`Pinguino`), y un reptil puede nadar y caminar (`Cocodrilo`).
* Modelarlas como interfaces evita forzar una jerarquía rígida o duplicar métodos entre distintas ramas de herencia.

### 3. ¿Qué diferencia existe entre `extends` e `implements`?
* **`extends`** establece una relación de **herencia** (ser un tipo de): una clase hereda atributos y métodos (concretos o abstractos) de una única superclase (en Java la herencia de clases es simple), o una interfaz extiende a otra(s) interfaz(es).
* **`implements`** establece una relación de **cumplimiento de contrato**: una clase se compromete a implementar los métodos definidos en una o más interfaces. Una misma clase puede `extends` una clase padre e `implements` múltiples interfaces a la vez.

### 4. ¿Por qué un animal puede pertenecer a varias colecciones?
Porque las colecciones almacenan **referencias al mismo objeto en memoria**, no copias independientes:
* Una colección puede recorrer todos los animales en orden de registro o calcular estadísticas generales.
* Otra estructura (como un mapa indexado por `id`) puede permitir búsquedas directas por identificador.
* De este modo, cualquier cambio en el estado del objeto se refleja de forma consistente en todo el sistema sin duplicar datos.

### 5. ¿Qué ventaja proporciona el retorno covariante?
El retorno covariante permite que un método sobrescrito en una subclase devuelva un **subtipo más específico** del tipo declarado en la superclase. Esto evita *castings* explícitos innecesarios cuando ya se trabaja con el tipo concreto y conserva el polimorfismo en la jerarquía.

### 6. ¿Por qué usar `instanceof` antes de un casting?
Realizar un *casting* hacia una subclase o interfaz cuando el objeto real no es compatible provoca una `ClassCastException` en tiempo de ejecución. Comprobar primero con `instanceof` asegura que la conversión sea válida y que solo se invoquen métodos propios de las capacidades reales del objeto.

### 7. ¿Qué ventajas ofrece `HashMap` frente a `ArrayList` al buscar por ID?
* **Mejor complejidad en búsquedas:** `HashMap.get(id)` accede directamente mediante la clave en tiempo promedio constante $O(1)$, mientras que buscar un ID en un `ArrayList` implica recorrer elementos secuencialmente en tiempo lineal $O(n)$.
* **Acceso directo por clave:** Permite asociar explícitamente el `id` sin depender de posiciones o índices dentro de una lista.

### 8. ¿Cómo incorporar una nueva especie sin modificar las clases existentes?
Siguiendo el principio **Abierto/Cerrado (OCP)**:
1. Crear la nueva clase en el paquete correspondiente extendiendo la subclase taxonómica adecuada (`Ave`, `Mamifero`, `Pez`, `Reptil` o `Invertebrado`).
2. Implementar únicamente las interfaces de capacidad (`Contratos.Animales.*`) que correspondan a la especie y definir su constructor de copia.
3. Instanciar y registrar la nueva especie desde el gestor o punto de entrada sin alterar `Animal`, las interfaces ni las especies ya implementadas.
