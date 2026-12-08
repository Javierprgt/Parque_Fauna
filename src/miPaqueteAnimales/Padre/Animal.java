package miPaqueteAnimales.Padre;

public abstract class Animal{
    private static int contador = 0;
    private static final int ENERGIA_MAXIMA = 100;
    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimentos;
    private String sonido;

    public int getCantidadAlimentos() {
        return cantidadAlimentos;
    }

    public void setCantidadAlimentos(int cantidadAlimentos) {
        if (cantidadAlimentos >= 0){
            this.cantidadAlimentos = cantidadAlimentos;
        } else {
            System.out.println("[ERROR]: El valor de alimentos on puede ser igual o menor que cero!");
            this.cantidadAlimentos = 0;
        }
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad >= 0){
            this.edad = edad;
        } else {
            System.out.println("[ERROR]: La edad no puede ser igual o menor que cero!");
            System.out.println("Se le asignara (0)");
            this.edad = 0;
        }

    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        if (energia >= 0 && energia <= ENERGIA_MAXIMA) this.energia = energia;
        else {
            System.out.println("[ERROR]: La energía no puede menor que cero o mayor que 100!");
            this.energia = ENERGIA_MAXIMA;
        }
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        if (habitat == null || habitat.trim().isEmpty()){
            System.out.println("[ERROR]: Ingrese un nombre para el habitat valido!");
            System.out.println("Se le asignara (Habitat)");
            this.habitat = "Habitat";
            return;
        }

        this.habitat = habitat.trim();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id >= 0){
            this.id = id;
        } else {
            System.out.println("[ERROR]: El ID no puede ser menor oigual que cero!");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()){
            System.out.println("[ERROR]: Ingrese un nombre valido!");
            System.out.println("Se le asignara (Sin nombre)");
            this.nombre = "Sin nombre";
            return;
        }

        this.nombre = nombre.trim();
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso >= 0) this.peso = peso;
        else {
            System.out.println("[ERROR]: El peso no puede menor  o igual que cero o mayor que 100!");
            System.out.println("Se le asignara (1)");
            this.peso = 1;
        }

    }

    public String getSonido() {
        return sonido;
    }

    public void setSonido(String sonido) {
        if (sonido == null || sonido.trim().isEmpty()){
            System.out.println("[ERROR]: Ingrese un sonido valido!");
            System.out.println("Se le asignara (Sonido)");
            this.sonido = "Sonido";
            return;
        }
        this.sonido = sonido.trim();
    }

    public Animal(){}

    public Animal(int cantidadAlimentos, int edad, int energia, String habitat, String nombre, double peso, String sonido) {
        setCantidadAlimentos(cantidadAlimentos);
        setEdad(edad);
        setEnergia(energia);
        setHabitat(habitat);
        contador++;
        setId(contador);
        setNombre(nombre);
        setPeso(peso);
        setSonido(sonido);
    }

    public void mostrarInfo(){
        System.out.println("| ID:"+id+" | Nombre: "+nombre+" | Edad: "+edad+" | Peso: "+peso+" kg | Habitat: "+habitat+" | Cantidad de alimento: "+cantidadAlimentos+" | ");
    }

    public abstract Animal copia();

    public abstract void emitirSonido();

    public abstract String obtenerTipoAnimal();

    public void descansar(){
        setEnergia(Math.min(ENERGIA_MAXIMA, energia+10));
    }

    public void descansar(int minutos){
        setEnergia(Math.min(ENERGIA_MAXIMA, energia+minutos));
    }

    public void alimentar(){
        setEnergia(Math.min(ENERGIA_MAXIMA, energia+20));
    }

    public void alimentar(int cantidad){
        setCantidadAlimentos(Math.max(0, cantidadAlimentos-cantidad));
        setEnergia(Math.min(ENERGIA_MAXIMA, energia+(cantidad*5)));
    }

    public void volar(){
        if (energia < 15){
            System.out.println("[ERROR]: Energía insuficiente!");
            return;
        }
        setEnergia(Math.max(0, energia-15));
        System.out.println("Energía: "+energia);
    }

    public void nadar(){
        if (energia < 10){
            System.out.println("[ERROR]: Energía insuficiente!");
            return;
        }
        setEnergia(Math.max(0, energia-10));
        System.out.println("Energía: "+energia);
    }

    public void caminar(){
        if (energia < 5){
            System.out.println("[ERROR]: Energía insuficiente!");
            return;
        }
        setEnergia(Math.max(0, energia-5));
        System.out.println("Energía: "+energia);
    }

    public void trepar(){
        if (energia < 12){
            System.out.println("[ERROR]: Energía insuficiente!");
            return;
        }
        setEnergia(Math.max(0, energia-12));
        System.out.println("Energía: "+energia);
    }

    public void correr(){
        if (energia < 20){
            System.out.println("[ERROR]: Energía insuficiente!");
            return;
        }
        setEnergia(Math.max(0, energia-20));
        System.out.println("Energía: "+energia);
    }

    public void bucear(){
        if (energia < 18){
            System.out.println("[ERROR]: Energía insuficiente!");
            return;
        }
        setEnergia(Math.max(0, energia-18));
        System.out.println("Energía: "+energia);
    }

    public void infoVolador(){
        System.out.printf("| %-4s | %10s | %12s | %n", "ID", "Nombre", "Capacidad");
        System.out.printf("| %-4d | %10s | %12s | %n", getId(), getNombre(), "Volar");
    }

    public void infoTrepador(){
        System.out.printf("| %-4s | %10s | %12s | %n", "ID", "Nombre", "Capacidad");
        System.out.printf("| %-4d | %10s | %12s | %n", getId(), getNombre(), "Trepar");
    }

    public void infoNadador(){
        System.out.printf("| %-4s | %10s | %12s | %n", "ID", "Nombre", "Capacidad");
        System.out.printf("| %-4d | %10s | %12s | %n", getId(), getNombre(), "Nadar");
    }

    public void infoCorredor(){
        System.out.printf("| %-4s | %10s | %12s | %n", "ID", "Nombre", "Capacidad");
        System.out.printf("| %-4d | %10s | %12s | %n", getId(), getNombre(), "Correro");
    }

    public void infoCaminante(){
        System.out.printf("| %-4s | %10s | %12s | %n", "ID", "Nombre", "Capacidad");
        System.out.printf("| %-4d | %10s | %12s | %n", getId(), getNombre(), "Caminar");
    }

    public void infoBuceador(){
        System.out.printf("| %-4s | %10s | %12s | %n", "ID", "Nombre", "Capacidad");
        System.out.printf("| %-4d | %10s | %12s | %n", getId(), getNombre(), "Bucear");
    }
}
