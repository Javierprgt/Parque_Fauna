package miPaqueteAnimales.clases.Aves;

import Contratos.Animales.Volador;
import miPaqueteAnimales.Subclases.Ave;

public class Aguila extends Ave implements Volador {
    private static final String HABITAT = "Montañas, bosques y zonas abiertas";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Chillido";

    public Aguila() {
    }

    public Aguila(int cantidadAlimentos, int edad, String nombre, double peso, double envergadura) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, envergadura);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+" dice: "+getSonido());
    }

    @Override
    public Aguila copia() {
        return new Aguila();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ave";
    }
}
