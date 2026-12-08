package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Buceador;
import Contratos.Animales.Caminante;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Castor extends Mamifero implements Caminante, Nadador, Buceador {
    public Castor() {}

    private static final String HABITAT = "Ríos y lagos con bosque";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Chasquido";

    public Castor(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Castor copia() {
        return new Castor();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
