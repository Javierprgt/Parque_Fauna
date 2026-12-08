package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Caminante;
import Contratos.Animales.Correrdor;
import miPaqueteAnimales.Subclases.Mamifero;

public class Guepardo extends Mamifero implements Caminante, Correrdor {
    public Guepardo() {
    }

    private static final String HABITAT = "Sabanas y llanuras de África";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Miau";

    public Guepardo(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public Guepardo copia() {
        return new Guepardo();
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
