package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Caminante;
import Contratos.Animales.Correrdor;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Perro extends Mamifero implements Caminante, Correrdor, Nadador {
    public Perro() {}

    private static final String HABITAT = "Doméstico (hogares y zonas urbanas)";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Guau";

    public Perro(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice: "+getSonido());
    }

    @Override
    public Perro copia() {
        return new Perro();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
