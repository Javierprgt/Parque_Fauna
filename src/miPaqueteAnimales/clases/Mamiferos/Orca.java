package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Buceador;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Orca extends Mamifero implements Nadador, Buceador {
    public Orca() {}

    private static final String HABITAT = "Océanos de todo el mundo";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Silbido";

    public Orca(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Orca copia() {
        return new Orca();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamifero";
    }
}
