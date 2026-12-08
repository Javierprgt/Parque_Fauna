package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Buceador;
import Contratos.Animales.Caminante;
import Contratos.Animales.Correrdor;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Nutria extends Mamifero implements Caminante, Correrdor, Buceador, Nadador {
    public Nutria() {
    }

    private static final String HABITAT = "Ríos, lagos y costas";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Chillido agudo";

    public Nutria(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Nutria copia() {
        return new Nutria();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
