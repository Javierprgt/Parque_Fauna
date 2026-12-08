package miPaqueteAnimales.Subclases;

import miPaqueteAnimales.Padre.Animal;

public abstract class Invertebrado extends Animal {
    private int numeroExtremidades;

    public int getNumeroExtremidades() {
        return numeroExtremidades;
    }

    public void setNumeroExtremidades(int numeroExtremidades) {
        if (numeroExtremidades >= 0){
            this.numeroExtremidades = numeroExtremidades;
        } else {
            System.out.println("[ERROR]: Asigne un numero igual o mayor que cero!");
            System.out.println("Se le asignara (0)");
            this.numeroExtremidades = 0;
        }
    }

    public Invertebrado() {
    }

    public Invertebrado(int cantidadAlimentos, int edad, int energia, String habitat, String nombre, double peso, String sonido, int numeroExtremidades) {
        super(cantidadAlimentos, edad, energia, habitat, nombre, peso, sonido);
        this.numeroExtremidades = numeroExtremidades;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Número de extremidades: "+numeroExtremidades+" | ");
    }
}
