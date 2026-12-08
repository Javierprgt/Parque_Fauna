package miPaqueteAnimales.clases.Mamiferos;

import Contratos.Animales.Buceador;
import Contratos.Animales.Nadador;
import miPaqueteAnimales.Subclases.Mamifero;

public class Delfin extends Mamifero implements Nadador, Buceador {
    public Delfin() {}

    private static final String HABITAT = "Océanos y costas";
    private static final int ENERGIA_INICIAL = 100;
    private static final String SONIDO = "Chasquido";

    public Delfin(int cantidadAlimentos, int edad, String nombre, double peso, String tipoPelaje) {
        super(cantidadAlimentos, edad, ENERGIA_INICIAL, HABITAT, nombre, peso, SONIDO, tipoPelaje);
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: " + getSonido());
    }

    @Override
    public Delfin copia() {
        return new Delfin();
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mamífero";
    }
}
