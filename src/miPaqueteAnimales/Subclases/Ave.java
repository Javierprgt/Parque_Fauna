package miPaqueteAnimales.Subclases;

import miPaqueteAnimales.Padre.Animal;

public abstract class Ave extends Animal {
    private double envergadura;

    public double getEnvergadura() {
        return envergadura;
    }

    public void setEnvergadura(double envergadura) {
        if (envergadura > 0){
            this.envergadura = envergadura;
        } else {
            System.out.println("[ERROR]: La envergadura debe ser mayor que 0!");
            System.out.println("Sele asiganra (1 m)");
            this.envergadura = 1.00;
        }
    }

    public Ave() {
    }

    public Ave(int cantidadAlimentos, int edad, int energia, String habitat, String nombre, double peso, String sonido, double envergadura) {
        super(cantidadAlimentos, edad, energia, habitat, nombre, peso, sonido);
        this.envergadura = envergadura;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Envergadura: "+envergadura+" m | ");
    }
}
