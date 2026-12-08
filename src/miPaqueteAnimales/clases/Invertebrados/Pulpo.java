package miPaqueteAnimales.clases.Invertebrados;

import Contratos.Animales.Buceador;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Invertebrado;

public class Pulpo extends Invertebrado implements Nadador, Buceador {
    public Pulpo() {
    }

    private static final String HABITAT = "Océanos, arrecifes y fondos rocosos";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Buff";

    public Pulpo(int cantidadAlimentos, int edad, String nombre, double peso,int numeroExtremidades) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, numeroExtremidades);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Pulpo copia() {
        return new Pulpo();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Invertebrado";
    }
}
