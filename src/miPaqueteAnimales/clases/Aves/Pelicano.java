package miPaqueteAnimales.clases.Aves;

import Contratos.Animales.Caminante;
import Contratos.Animales.Nadador;
import Contratos.Animales.Volador;
import miPaqueteAnimales.Subclases.Ave;

public class Pelicano extends Ave implements Caminante, Nadador, Volador {
    public Pelicano() {}

    private static final String HABITAT = "Costas, lagos y estuarios";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Grunido";

    public Pelicano(int cantidadAlimentos, int edad, String nombre, double peso, double envergadura) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, envergadura);
    }


    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Pelicano copia() {
        return new Pelicano();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }
}
