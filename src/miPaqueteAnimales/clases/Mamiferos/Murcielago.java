package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Caminante;
import Contratos.Animales.Volador;
import miPaqueteAnimales.Subclases.Ave;
import miPaqueteAnimales.Subclases.Mamifero;

public class Murcielago extends Mamifero implements Caminante, Volador {
    public Murcielago() {}

    private static final String HABITAT = "Cuevas, bosques y zonas urbanas";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Chillido";

    public Murcielago(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Murcielago copia() {
        return new Murcielago();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
