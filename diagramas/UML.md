classDiagram
    direction TB

    class Volador {
        <<interface>>
        +volar()
    }
    class Caminante {
        <<interface>>
        +caminar()
    }
    class Correrdor {
        <<interface>>
        +correr()
    }
    class Nadador {
        <<interface>>
        +nadar()
    }
    class Trepador {
        <<interface>>
        +trepar()
    }
    class Buceador {
        <<interface>>
        +bucear()
    }

    class Animal {
        <<abstract>>
        -static int contadorId
        -int id
        -String nombre
        -int edad
        -double peso
        -int energia
        -int cantidadAlimentos
        +Animal(nombre, edad, peso, energia, cantidadAlimentos)
        +Animal(Animal otro)
        +copia() Animal
        +mostrarInfo()*
        +obtenerTipoAnimal()*
    }

    class Ave {
        <<abstract>>
    }
    class Mamifero {
        <<abstract>>
    }
    class Pez {
        <<abstract>>
    }
    class Reptil {
        <<abstract>>
    }
    class Invertebrado {
        <<abstract>>
    }

    class Aguila {
        +Aguila(Aguila otro)
    }
    class Pato {
        +Pato(Pato otro)
    }
    class Pinguino {
        +Pinguino(Pinguino otro)
    }
    class Perro {
        +Perro(Perro otro)
    }
    class Murcielago {
        +Murcielago(Murcielago otro)
    }
    class Tiburon {
        +Tiburon(Tiburon otro)
    }
    class Cocodrilo {
        +Cocodrilo(Cocodrilo otro)
    }
    class Pulpo {
        +Pulpo(Pulpo otro)
    }

    class ParqueFauna {
        -List~Animal~ animales
        -Map~Integer, Animal~ animalesPorId
        +actividadAnimal(int id)
        +duplicarAnimal(int id)
        +animalVariasCapacidades()
        +mostrarEstadisticas()
    }

    class Main {
        +main(String[] args)$
    }

    Animal <|-- Ave : extends
    Animal <|-- Mamifero : extends
    Animal <|-- Pez : extends
    Animal <|-- Reptil : extends
    Animal <|-- Invertebrado : extends

    Ave <|-- Aguila
    Ave <|-- Pato
    Ave <|-- Pinguino
    Mamifero <|-- Perro
    Mamifero <|-- Murcielago
    Pez <|-- Tiburon
    Reptil <|-- Cocodrilo
    Invertebrado <|-- Pulpo

    Aguila ..|> Volador : implements
    Pato ..|> Volador
    Pato ..|> Nadador
    Pato ..|> Caminante
    Pinguino ..|> Nadador
    Pinguino ..|> Caminante
    Perro ..|> Caminante
    Perro ..|> Correrdor
    Murcielago ..|> Volador
    Tiburon ..|> Nadador
    Tiburon ..|> Buceador
    Cocodrilo ..|> Caminante
    Cocodrilo ..|> Nadador
    Pulpo ..|> Nadador
    Pulpo ..|> Buceador

    ParqueFauna o-- Animal : gestiona
    Main --> ParqueFauna : usa
