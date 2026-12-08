package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Buceador;
import Contratos.Animales.Caminante;
import Contratos.Animales.Correrdor;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Hipopotamo extends Mamifero implements Caminante, Nadador, Correrdor, Buceador {
    public Hipopotamo() {}

    private static final String HABITAT = "Ríos y lagos de África";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Grunido";

    public Hipopotamo(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Hipopotamo copia() {
        return new Hipopotamo();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamíferos";
    }
}
