package miPaqueteAnimales.clases.Reptiles;

import Contratos.Animales.Buceador;
import Contratos.Animales.Caminante;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Reptil;

public class Cocodrilo extends Reptil implements Caminante, Nadador, Buceador {
    public Cocodrilo() {}

    private static final String HABITAT = "Ríos, pantanos y manglares tropicales";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Rugido";

    public Cocodrilo(int cantidadAlimentos, int edad, String nombre, double peso, double temperaturaCorporal) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Cocodrilo copia() {
        return new Cocodrilo();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Reptil";
    }
}
