package miPaqueteAnimales.Subclases;

import miPaqueteAnimales.Padre.Animal;

public abstract class Reptil extends Animal {
    private double temperaturaCorporal;

    public double getTemperaturaCorporal() {
        return temperaturaCorporal;
    }

    public void setTemperaturaCorporal(double temperaturaCorporal) {
        if (temperaturaCorporal > 0){
            this.temperaturaCorporal = temperaturaCorporal;
        } else {
            System.out.println("[ERROR]: Ingrese una temperatura corporal mayor que cero!");
            System.out.println("Se le asignara (1)");
            this.temperaturaCorporal = 1.00;
        }
    }

    public Reptil() {
    }

    public Reptil(int cantidadAlimentos, int edad, int energia, String habitat, String nombre, double peso, String sonido, double temperaturaCorporal) {
        super(cantidadAlimentos, edad, energia, habitat, nombre, peso, sonido);
        this.temperaturaCorporal = temperaturaCorporal;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Temperatura corporal: "+temperaturaCorporal+" | ");
    }
}
