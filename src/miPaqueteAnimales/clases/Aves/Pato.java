package miPaqueteAnimales.clases.Aves;

import Contratos.Animales.Caminante;
import Contratos.Animales.Nadador;
import Contratos.Animales.Volador;
import miPaqueteAnimales.Subclases.Ave;

public class Pato extends Ave implements Nadador, Volador, Caminante{
        public Pato() {
    }

    private static final String HABITAT = "Lagos, ríos y humedales";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Cuac";

    public Pato(int cantidadAlimentos, int edad, String nombre, double peso, double envergadura) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, envergadura);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice: "+getSonido());
    }

    @Override
    public Pato copia(){
        return new Pato();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }
}
