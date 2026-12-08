package miPaqueteAnimales.clases.Aves;

import Contratos.Animales.Caminante;
import Contratos.Animales.Correrdor;
import miPaqueteAnimales.Subclases.Ave;

public class Avestruz extends Ave implements Caminante, Correrdor {
    private static final String HABITAT = "Sabanas y desiertos de África";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Bramido";

    public Avestruz() {}

    public Avestruz(int cantidadAlimentos, int edad, String nombre, double peso, double envergadura) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, envergadura);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Avestruz copia() {
        return new Avestruz();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }
}
