package miPaqueteAnimales.clases.Peces;

import Contratos.Animales.Buceador;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Pez;

public class Tiburon extends Pez implements Nadador, Buceador {
    public Tiburon() {}

    private static final String HABITAT = "Océanos y mares";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Silencio";

    public Tiburon(int cantidadAlimentos, int edad, String nombre, double peso, String tipoAgua) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoAgua);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Tiburon copia() {
        return new Tiburon();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pez";
    }
}
