package miPaqueteAnimales.Subclases;

import miPaqueteAnimales.Padre.Animal;

public abstract class Pez extends Animal {
    private String tipoAgua;

    public String getTipoAgua() {
        return tipoAgua;
    }

    public void setTipoAgua(String tipoAgua) {
        if (tipoAgua == null || tipoAgua.trim().isEmpty()){
            System.out.println("[ERROR]: Ingrese un tipo de gua valido!");
            System.out.println("Se el asignara (Tipo no asignado");
            this.tipoAgua = "Tipo no asignado";
            return;
        }
        this.tipoAgua = tipoAgua.trim();
    }

    public Pez() {
    }

    public Pez(int cantidadAlimentos, int edad, int energia, String habitat, String nombre, double peso, String sonido, String tipoAgua) {
        super(cantidadAlimentos, edad, energia, habitat, nombre, peso, sonido);
        this.tipoAgua = tipoAgua;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo de agua: "+tipoAgua+" | ");
    }
}
