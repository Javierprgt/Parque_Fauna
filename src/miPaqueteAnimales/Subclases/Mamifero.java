package miPaqueteAnimales.Subclases;

import miPaqueteAnimales.Padre.Animal;

public abstract class Mamifero extends Animal {
    private String tipoPelaje;

    public String getTipoPelaje() {
        return tipoPelaje;
    }

    public void setTipoPelaje(String tipoPelaje) {
        if (tipoPelaje == null || tipoPelaje.trim().isEmpty()){
            System.out.println("[ERROR]: Ingrese un pelaje valido!");
            System.out.println("Se leasignara (Sin pelaje Asignado)");
            this.tipoPelaje = "Sin pelaje Asignado";
            return;
        }
        this.tipoPelaje = tipoPelaje.trim();
    }

    public Mamifero() {
    }

    public Mamifero(int cantidadAlimentos, int edad, int energia, String habitat, String nombre, double peso, String sonido, String tipoPelaje) {
        super(cantidadAlimentos, edad, energia, habitat, nombre, peso, sonido);
        this.tipoPelaje = tipoPelaje;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo pelaje: "+tipoPelaje+" | ");
    }
}
