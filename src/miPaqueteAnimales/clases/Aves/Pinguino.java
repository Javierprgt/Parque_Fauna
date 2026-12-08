package miPaqueteAnimales.clases.Aves;

import Contratos.Animales.Buceador;
import Contratos.Animales.Caminante;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Ave;

public class Pinguino extends Ave implements Nadador, Caminante, Buceador {
    public Pinguino() {
    }

    private static final String HABITAT = "Costas y aguas frías del hemisferio sur";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Graznido";

    public Pinguino(int cantidadAlimentos, int edad, String nombre, double peso, double envergadura) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, envergadura);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice: "+getSonido());
    }

    @Override
    public Pinguino copia(){
        return new Pinguino();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }
}
