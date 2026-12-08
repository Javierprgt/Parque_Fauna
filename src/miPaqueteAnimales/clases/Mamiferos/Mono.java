package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Caminante;
import Contratos.Animales.Correrdor;
import Contratos.Animales.Trepador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Mono extends Mamifero  implements Trepador, Caminante, Correrdor {
    public Mono() {
    }

    private static final String HABITAT = "Selvas tropicales";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Chillido";

    public Mono(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Mono copia() {
        return new Mono();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
