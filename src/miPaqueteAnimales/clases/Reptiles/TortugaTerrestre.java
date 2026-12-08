package miPaqueteAnimales.clases.Reptiles;

import Contratos.Animales.Caminante;
import miPaqueteAnimales.Subclases.Reptil;

public class TortugaTerrestre extends Reptil implements Caminante {
    public TortugaTerrestre() {
    }

    private static final String HABITAT = "Desiertos, sabanas y bosques secos";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Grunido suave";

    public TortugaTerrestre(int cantidadAlimentos, int edad, String nombre, double peso, double temperaturaCorporal) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, temperaturaCorporal);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice: "+getSonido());
    }

    @Override
    public TortugaTerrestre copia() {
        return new TortugaTerrestre();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Reptil";
    }
}
