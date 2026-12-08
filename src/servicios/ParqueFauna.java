package servicios;

import Contratos.Animales.*;
import miPaqueteAnimales.Padre.Animal;
import miPaqueteAnimales.Subclases.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ParqueFauna {
    private ArrayList<Animal> animales = new ArrayList<>();
    private HashMap<Integer, Animal> animalesPorId = new HashMap<>();
    private ArrayList<Volador> voladores = new ArrayList<>();
    private ArrayList<Nadador> nadadores = new ArrayList<>();
    private ArrayList<Caminante> caminantes = new ArrayList<>();
    private ArrayList<Trepador> trepadores = new ArrayList<>();
    private ArrayList<Correrdor> corredores = new ArrayList<>();
    private ArrayList<Buceador> buceadores = new ArrayList<>();

    private void clasificar(Animal animal){
        if (animal instanceof Volador) voladores.add((Volador) animal);
        if (animal instanceof Nadador) nadadores.add((Nadador) animal);
        if (animal instanceof Caminante) caminantes.add((Caminante) animal);
        if (animal instanceof Trepador) trepadores.add((Trepador) animal);
        if (animal instanceof Correrdor) corredores.add((Correrdor) animal);
        if (animal instanceof Buceador) buceadores.add((Buceador) animal);
    }

    public boolean registrar(Animal animal) {
        if (animal == null) {
            return false;
        }
        if (animalesPorId.containsKey(animal.getId())) {
            System.out.println("[ERROR]: Ya existe un animal con el ID " + animal.getId());
            return false;
        }
        animales.add(animal);
        animalesPorId.put(animal.getId(), animal);
        clasificar(animal);
        return true;
    }

    public void mostrarAnimales() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        System.out.println("===== ANIMALES REGISTRADOS (" + animales.size() + ") =====");
        for (Animal a : animales) {
            System.out.println("[" + a.obtenerTipoAnimal() + "]");
            a.mostrarInfo();
        }
    }

    public void animalPorID(int id) {
        Animal a = animalesPorId.get(id);
        if (a == null) {
            System.out.println("[ERROR]: No se encontró ningún animal con ese ID!");
            return;
        }
        a.mostrarInfo();
    }

    public void animalPorNombre(String nombre){
        if (animales.isEmpty()) {
            System.out.println("[ERROR]: No hay animales registrados.");
            return;
        }
        boolean encontrado=false;
        for (Animal a : animales) {
            if (a.getNombre().equalsIgnoreCase(nombre.trim())){
                a.mostrarInfo();
                encontrado = true;
            }
        }
        if (!encontrado){
            System.out.println("[ERROR]: No se encontró ningún animal con ese nombre!");
        }
    }

    public void modificarAnimal(int id){
        Scanner sc = new Scanner(System.in);
        Animal a = animalesPorId.get(id);
        if (a == null) {
            System.out.println("[ERROR]: No se encontró ningún animal con ese ID!");
            return;
        }
        int opc;
        do {
            System.out.println("Atributo a modificar:");
            System.out.println(" 1. Nombre");
            System.out.println(" 2. Edad");
            System.out.println(" 3. Peso");
            System.out.println(" 4. Cantidad Alimento");
            System.out.println(" 5. Energia");
            System.out.println(" 6. Habitat");
            System.out.println(" 7. Sonido");
            if (a instanceof Ave) {
                System.out.println(" 8. Envergadura de alas");
            } else if (a instanceof Invertebrado) {
                System.out.println(" 8. Número de extremidades");
            } else if (a instanceof Mamifero) {
                System.out.println(" 8. Tipo de pelaje");
            } else if (a instanceof Pez) {
                System.out.println(" 8. Tipo de agua");
            } else if (a instanceof Reptil) {
                System.out.println(" 8. Temperatura corporal");
            }
            System.out.println(" 0. Salir");
            System.out.print("Seleccione una opcion:" );
            opc = sc.nextInt();
            sc.nextLine();
            switch (opc){
                case 1:{

                    System.out.print("Nuevo nombre: ");
                    a.setNombre(sc.nextLine());
                    break;

                }
                case 2:{

                    System.out.print("Nueva edad: ");
                    a.setEdad(sc.nextInt());
                    sc.nextLine();
                    break;

                }
                case 3:{

                    System.out.print("Nuevo peso: ");
                    a.setPeso(sc.nextDouble());
                    sc.nextLine();
                    break;

                }
                case 4: {

                    System.out.print("Nueva cantidad de alimento: ");
                    a.setCantidadAlimentos(sc.nextInt());
                    sc.nextLine();
                    break;

                }
                case 5:{

                    System.out.print("Nueva enería: ");
                    a.setEnergia(sc.nextInt());
                    sc.nextLine();
                    break;

                }
                case 6:{

                    System.out.print("Nuevo habitat: ");
                    a.setHabitat(sc.nextLine());
                    break;

                }
                case 7:{

                    System.out.print("Nuevo sonido: ");
                    a.setSonido(sc.nextLine());
                    break;

                }
                case 8:{

                    if (a instanceof Ave){
                        System.out.print("Nueva envergadura (m): ");
                        ((Ave) a).setEnvergadura(sc.nextDouble());
                        sc.nextLine();
                    } else if (a instanceof Invertebrado) {
                        System.out.print("Nuevo numero de extfremidades: ");
                        ((Invertebrado) a).setNumeroExtremidades(sc.nextInt());
                        sc.nextLine();
                    } else if (a instanceof Mamifero){
                        System.out.print("Nuevo tipo de pelaje: ");
                        ((Mamifero) a).setTipoPelaje(sc.nextLine());
                    } else if (a instanceof Pez) {
                        System.out.print("Nuevo tipo de agua: ");
                        ((Pez) a).setTipoAgua(sc.nextLine());
                    } else if (a instanceof Reptil) {
                        System.out.print("Nueva temperatura corporal: ");
                        ((Reptil) a).setTemperaturaCorporal(sc.nextDouble());
                        sc.nextLine();
                    }
                    break;

                }
                case 0: {

                    System.out.println("Volviendo!");
                    break;

                }
                default:{

                    System.out.println("[ERROR]: Ingrese una opcion valida!");
                    break;

                }
            }
        } while (opc != 0);

    }

    public void desclasificar(Animal a){
        voladores.remove(a);
        nadadores.remove(a);
        caminantes.remove(a);
        trepadores.remove(a);
        corredores.remove(a);
        buceadores.remove(a);
    }

    public void eliminarAnimal(int id){
        Animal a = animalesPorId.get(id);
        if (a == null) {
            System.out.println("[ERROR]: No se encontró ningún animal con ese ID!");
            return;
        }
        animales.remove(a);
        animalesPorId.remove(id);
        desclasificar(a);
        System.out.println("Animal eliminado: " + a.getNombre() + " (ID " + id + ")");
    }

    public void escucharSonidos() {
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal a : animales) {
            a.getNombre();
            a.emitirSonido();
        }
    }

    public void conteo(){
        int cont_aves = 0;
        int cont_mamiferos = 0;
        int cont_invertebrados = 0;
        int cont_peces = 0;
        int cont_reptiles = 0;
        for (Animal a : animales) {
            if (a instanceof Ave) cont_aves++;
            else if (a instanceof Invertebrado) cont_invertebrados++;
            else if (a instanceof Mamifero) cont_mamiferos++;
            else if (a instanceof Pez) cont_peces++;
            else if (a instanceof Reptil) cont_reptiles++;
        }
        System.out.println("===== ESTADÍSTICAS POR TIPO =====");
        System.out.printf("| %-14s | %8s |%n", "Tipo", "Cantidad");
        System.out.printf("| %-14s | %8d |%n", "Aves", cont_aves);
        System.out.printf("| %-14s | %8d |%n", "Invertebrados", cont_invertebrados);
        System.out.printf("| %-14s | %8d |%n", "Mamíferos", cont_mamiferos);
        System.out.printf("| %-14s | %8d |%n", "Peces", cont_peces);
        System.out.printf("| %-14s | %8d |%n", "Reptiles", cont_reptiles);
        System.out.printf("| %-14s | %8d |%n", "Total", animales.size());
    }

    public void conteoCapacidad(){
        int cont_buceadores = 0;
        int cont_caminantes = 0;
        int cont_corredores = 0;
        int cont_nadadores = 0;
        int cont_trepadores = 0;
        int cont_voladores = 0;
        for (Animal a : animales) {
            if (a instanceof Volador) cont_voladores++;
            if (a instanceof Buceador) cont_buceadores++;
            if (a instanceof Caminante) cont_caminantes++;
            if (a instanceof Correrdor) cont_corredores++;
            if (a instanceof Nadador) cont_nadadores++;
            if (a instanceof Trepador) cont_trepadores++;
        }
        System.out.println("===== ESTADÍSTICAS POR TIPO =====");
        System.out.printf("| %-14s | %8s |%n", "Tipo", "Cantidad");
        System.out.printf("| %-14s | %8d |%n", "Buceadores", cont_buceadores);
        System.out.printf("| %-14s | %8d |%n", "Caminantes", cont_caminantes);
        System.out.printf("| %-14s | %8d |%n", "Corredores", cont_corredores);
        System.out.printf("| %-14s | %8d |%n", "Nadadores", cont_nadadores);
        System.out.printf("| %-14s | %8d |%n", "Trepadores", cont_trepadores);
        System.out.printf("| %-14s | %8d |%n", "Voladores", cont_voladores);
        System.out.printf("| %-14s | %8d |%n", "Total", animales.size());
    }

    public void animalesPorTipo(){
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        ArrayList<Animal> ave = new ArrayList<>();
        ArrayList<Animal> invertebrado = new ArrayList<>();
        ArrayList<Animal> mamifero = new ArrayList<>();
        ArrayList<Animal> pez = new ArrayList<>();
        ArrayList<Animal> reptil = new ArrayList<>();
        for (Animal a : animales) {
            if (a instanceof Ave) ave.add(a);
            else if (a instanceof Invertebrado) invertebrado.add(a);
            else if (a instanceof Mamifero) mamifero.add(a);
            else if (a instanceof Pez) pez.add(a);
            else if (a instanceof Reptil) reptil.add(a);
        }
        System.out.println("===== CLASIFICACIÓN POR TIPO =====");
        System.out.println("=== AVES ===");
        System.out.printf("| %-4s | %-10s | %-12s | %n", "ID", "Nombre", "Tipo");
        for (Animal a: ave) {
            System.out.printf("| %-4d | %10s | %12s | %n", a.getId(),a.getNombre(),a.obtenerTipoAnimal());
        }
        System.out.println("=== INVERTEBRADOS ===");
        System.out.printf("| %-4s | %10s | %12s | %n", "ID", "Nombre", "Tipo");
        for (Animal a: invertebrado) {
            System.out.printf("| %-4d | %10s | %12s | %n", a.getId(),a.getNombre(),a.obtenerTipoAnimal());
        }
        System.out.println("=== MAMÍFEROS ===");
        System.out.printf("| %-4s | %10s | %12s | %n", "ID", "Nombre", "Tipo");
        for (Animal a: mamifero) {
            System.out.printf("| %-4d | %10s | %12s | %n", a.getId(),a.getNombre(),a.obtenerTipoAnimal());
        }
        System.out.println("=== PECES ===");
        System.out.printf("| %-4s | %10s | %12s | %n", "ID", "Nombre", "Tipo");
        for (Animal a: pez) {
            System.out.printf("| %-4d | %10s | %12s | %n", a.getId(),a.getNombre(),a.obtenerTipoAnimal());
        }
        System.out.println("=== REPTILES ===");
        System.out.printf("| %-4s | %10s | %12s | %n", "ID", "Nombre", "Tipo");
        for (Animal a: reptil) {
            System.out.printf("| %-4d | %10s | %12s | %n", a.getId(),a.getNombre(),a.obtenerTipoAnimal());
        }
    }

    public void animalesPorCapacidad(){
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        System.out.println("===== CLASIFICACIÓN POR CAPACIDAD =====");
        System.out.println("=== BUCEADORES ===");
        for (Buceador a : buceadores){
            a.infoBuceador();
        }
        System.out.println("=== CAMINANTES ===");
        for (Caminante a : caminantes){
            a.infoCaminante();
        }
        System.out.println("=== CORREDORES ===");
        for (Correrdor a : corredores){
            a.infoCorredor();
        }
        System.out.println("=== NADADORES ===");
        for (Nadador a : nadadores){
            a.infoNadador();
        }
        System.out.println("=== TREPADOR ===");
        for (Trepador a : trepadores){
            a.infoTrepador();
        }
        System.out.println("=== VOLADORES ===");
        for (Volador a : voladores){
            a.infoVolador();
        }
    }

    public void actividadAnimal(int id){
        Scanner sc = new Scanner(System.in);
        Animal a = animalesPorId.get(id);
        if (a == null) {
            System.out.println("[ERROR]: No se encontró ningún animal con ese ID!");
            return;
        }
        a.mostrarInfo();
        a.obtenerTipoAnimal();
        System.out.println(" Actividades");
        int cont = 0;
        if (a instanceof Volador){
            cont++;
            System.out.println(cont+". Volar");
        }
        if (a instanceof Nadador){
            cont++;
            System.out.println(cont+". Nadar");
        }
        if (a instanceof Caminante){
            cont++;
            System.out.println(cont+". Caminar");
        }
        if (a instanceof Trepador){
            cont++;
            System.out.println(cont+". Trepar");
        }
        if (a instanceof Correrdor){
            cont++;
            System.out.println(cont+". Correr");
        }
        if (a instanceof Buceador){
            cont++;
            System.out.println(cont+". Bucear");
        }
        System.out.print("Seleccione una opción: ");
        int opc = sc.nextInt();
        sc.nextLine();
        int opcActual = 0;
        boolean accionRealizada = false;
        if (a instanceof Volador) {
            opcActual++;
            if (opc == opcActual) {
                int antes = a.getEnergia();
                ((Volador) a).volar();
                if (a.getEnergia() != antes) System.out.println("El animal está volando!");
                accionRealizada = true;
            }
        }
        if (!accionRealizada && a instanceof Nadador){
            opcActual++;
            if (opc == opcActual){
                ((Nadador) a).nadar();
                System.out.println("El anial esta nadando!");
                accionRealizada = true;
            }
        }
        if (!accionRealizada && a instanceof Caminante){
            opcActual++;
            if (opc == opcActual){
                ((Caminante) a).caminar();
                System.out.println("El anial esta caminando!");
                accionRealizada = true;
            }
        }
        if (!accionRealizada && a instanceof Trepador){
            opcActual++;
            if (opc == opcActual){
                ((Trepador) a).trepar();
                System.out.println("El anial esta trepando!");
                accionRealizada = true;
            }
        }
        if (!accionRealizada && a instanceof Correrdor){
            opcActual++;
            if (opc == opcActual){
                ((Correrdor) a).correr();
                System.out.println("El anial esta corriendo!");
                accionRealizada = true;
            }
        }
        if (!accionRealizada && a instanceof Buceador){
            opcActual++;
            if (opc == opcActual){
                ((Buceador) a).bucear();
                System.out.println("El anial esta buceando!");
                accionRealizada = true;
            }
        }
        if (!accionRealizada){
            System.out.println("[ERROR]: Opcion no valida!");
        }
    }

    public void alimentarAnimal(int id){
        Scanner sc = new Scanner(System.in);
        Animal a = animalesPorId.get(id);
        if (a == null) {
            System.out.println("[ERROR]: No se encontró ningún animal con ese ID!");
            return;
        }
        System.out.println("| Cantidad de alimento (unidades): "+a.getCantidadAlimentos()+" | ");
        if (a.getCantidadAlimentos() <= 0){
            System.out.println("[ERROR]: No hay alimento suficiente!");
            return;
        }
        System.out.print("Ingrese la cantidad de alimento a dar(unidades): ");
        int cantidad = sc.nextInt();
        sc.nextLine();
        a.alimentar(cantidad);
        System.out.print(a.getNombre()+" comio!");
    }

    public void descansarAnimal(int id){
        Scanner sc = new Scanner(System.in);
        Animal a = animalesPorId.get(id);
        if (a == null) {
            System.out.println("[ERROR]: No se encontró ningún animal con ese ID!");
            return;
        }
        System.out.println("| Cantidad de energía: "+a.getEnergia()+" | ");
        System.out.print("Ingrese los minutos de descanso: ");
        int minutos = sc.nextInt();
        sc.nextLine();
        a.descansar(minutos);
        System.out.print(a.getNombre()+" descanso!");
    }

    public void duplicarAnimal(int id){
        Scanner sc = new Scanner(System.in);
        Animal a = animalesPorId.get(id);
        if (a == null) {
            System.out.println("[ERROR]: No se encontró ningún animal con ese ID!");
            return;
        }
        a.copia();
    }

    public void animalVariasCapacidades(){
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        boolean hayAlguno = false;
        for (Animal a: animales){
            ArrayList<String> capacidades = new ArrayList<>();
            if (a instanceof Volador) {
                capacidades.add("Volar");
            }
            if (a instanceof Caminante) {
                capacidades.add("Caminar");
            }
            if (a instanceof Correrdor) {
                capacidades.add("Correr");
            }
            if (a instanceof Nadador) {
                capacidades.add("Nadar");
            }
            if (a instanceof Trepador) {
                capacidades.add("Trepar");
            }
            if (a instanceof Buceador) {
                capacidades.add("Bucear");
            }
            if (capacidades.size() > 1) {
                hayAlguno = true;
                a.mostrarInfo();
                System.out.print("| Capacidades: ");
                for (String cap : capacidades) {
                    System.out.print(cap+" | ");
                }
                System.out.println();
            }
        }
        if (!hayAlguno) {
            System.out.println("[ERROR]: No hay animales con más de una capacidad!");
        }
    }

    public void mostrarEstadisticas(){
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados!");
            return;
        }
        System.out.println("=== TOTAL DE ANIMALES ===");
        System.out.println("| Total de animales: "+animales.size()+" |");
        System.out.println("=== TOTAL DE ANIMALES POR TIPO ===");
        conteo();
        System.out.println("=== TOTAL DE ANIMALES POR CAPACIDADES ===");
        conteoCapacidad();
        System.out.println("=== CAPACIDADES DE LOS ANIMALES ===");
        for (Animal a: animales){
            ArrayList<String> capacidades = new ArrayList<>();
            if (a instanceof Volador) {
                capacidades.add("Volar");
            }
            if (a instanceof Caminante) {
                capacidades.add("Caminar");
            }
            if (a instanceof Correrdor) {
                capacidades.add("Correr");
            }
            if (a instanceof Nadador) {
                capacidades.add("Nadar");
            }
            if (a instanceof Trepador) {
                capacidades.add("Trepar");
            }
            if (a instanceof Buceador) {
                capacidades.add("Bucear");
            }
            System.out.print("| "+a.getId()+" | "+a.getNombre()+" | Capacidades: ");
            for (String cap : capacidades) {
                System.out.print(cap+" - ");
            }
            System.out.println();
        }
        System.out.println("=== PROMEDIO DE EDAD ===");
        int cont = 0;
        for (Animal a: animales){
            cont+= a.getEdad();
        }
        double prom = (double) cont / animales.size();
        System.out.println("| Promedio: "+prom+" |");

        System.out.println("=== PROMEDIO DE PESO ===");
        double cont1 = 0;
        for (Animal b: animales){
            cont1+= b.getPeso();
        }
        double prom1 = cont1 / animales.size();
        System.out.println("| Promedio: "+prom1+" |");

        System.out.println("=== PROMEDIO DE ENERGÍA ===");
        int cont2 = 0;
        for (Animal a: animales){
            cont2+= a.getEnergia();
        }
        double prom2 = (double) cont2 / animales.size();
        System.out.println("| Promedio: "+prom2+" |");

        System.out.println("=== ANIMAL DE MAYOR PESO Y EDAD ===");
        double peso = 0;
        int edad = 0;
        String nombre = "";
        String nombre1 = "";
        for (Animal a: animales){
            if (peso < a.getPeso()){
                peso = a.getPeso();
                nombre = a.getNombre();
            }
            if (edad < a.getEdad()){
                edad = a.getEdad();
                nombre1 = a.getNombre();
            }
        }
        System.out.println("| Mayor peso | "+nombre+" | "+peso+" |");
        System.out.println("| Mayor edad | "+nombre1+" | "+edad+" |");

        System.out.println("=== ANIMALES CON ENERGIA INFERIOR A 20 ===");
        for (Animal a: animales){
            if (a.getEnergia()<20){
                System.out.println("| "+a.getNombre()+" | "+a.getEnergia()+" |");
            }
        }

        System.out.println("=== TOTAL DE ALIMENTO ===");
        int contAlimentos = 0;
        for (Animal a: animales){
            contAlimentos+= a.getCantidadAlimentos();
        }
        System.out.println("| Total de alimentos: "+contAlimentos+" |");
    }
}



















