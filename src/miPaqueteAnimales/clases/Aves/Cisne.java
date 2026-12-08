package miPaqueteAnimales.clases.Aves;

import Contratos.Animales.Caminante;
import Contratos.Animales.Nadador;
import Contratos.Animales.Volador;
import miPaqueteAnimales.Subclases.Ave;

public class Cisne extends Ave implements Caminante, Nadador, Volador {
    private static final String HABITAT = "Lagos, lagunas y ríos tranquilos";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Bufido";

    public Cisne() {}

    public Cisne(int cantidadAlimentos, int edad, String nombre, double peso, double envergadura) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, envergadura);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Cisne copia() {
        return new Cisne();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }
}
