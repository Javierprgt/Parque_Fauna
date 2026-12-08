package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Caminante;
import Contratos.Animales.Trepador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Koala extends Mamifero implements Caminante, Trepador {
    public Koala() {
    }

    private static final String HABITAT = "Bosques de eucalipto (Australia)";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Bramido";

    public Koala(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Koala copia() {
        return new Koala();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
