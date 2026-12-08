package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Caminante;
import Contratos.Animales.Correrdor;
import Contratos.Animales.Trepador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Gato extends Mamifero implements Caminante, Correrdor, Trepador {
    public Gato() {
    }

    private static final String HABITAT = "Doméstico (hogares y zonas urbanas)";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Miau";

    public Gato(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice: "+getSonido());
    }

    @Override
    public Gato copia(){
        return new Gato();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
