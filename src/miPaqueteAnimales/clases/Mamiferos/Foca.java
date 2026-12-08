package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Buceador;
import Contratos.Animales.Caminante;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Foca extends Mamifero implements Caminante, Nadador, Buceador {
    public Foca() {}

    private static final String HABITAT = "Costas y aguas frías";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Ladrido marino";

    public Foca(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Foca copia() {
        return new Foca();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
