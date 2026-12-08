package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Caminante;
import Contratos.Animales.Correrdor;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Lobo extends Mamifero implements Caminante, Correrdor, Nadador {
    public Lobo() {}

    private static final String HABITAT = "Bosques, tundra y montañas";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Aullido";

    public Lobo(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Lobo copia() {
        return new Lobo();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
