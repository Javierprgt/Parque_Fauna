package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Caminante;
import Contratos.Animales.Correrdor;
import Contratos.Animales.Nadador;
import Contratos.Animales.Trepador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Ardilla extends Mamifero implements Caminante, Correrdor, Trepador, Nadador {
    public Ardilla() {}

    private static final String HABITAT = "Bosques";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Chirrido";

    public Ardilla(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Ardilla copia(){
        return new Ardilla();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
