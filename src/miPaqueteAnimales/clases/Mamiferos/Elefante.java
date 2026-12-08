package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Caminante;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Elefante extends Mamifero implements Caminante, Nadador {
    public Elefante() {}

    private static final String HABITAT = "Sabanas y bosques de África y Asia";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Barrito";

    public Elefante(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Elefante copia() {
        return new Elefante();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
