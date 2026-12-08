package app;

import miPaqueteAnimales.clases.Aves.*;
import miPaqueteAnimales.clases.Invertebrados.Pulpo;
import miPaqueteAnimales.clases.Mamiferos.*;
import miPaqueteAnimales.clases.Peces.Tiburon;
import miPaqueteAnimales.clases.Reptiles.Cocodrilo;
import miPaqueteAnimales.clases.Reptiles.TortugaTerrestre;
import servicios.ParqueFauna;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opc;
        ParqueFauna parqueFauna = new ParqueFauna();

        parqueFauna.mostrarAnimales();

        System.out.println("========== ZOO - QUITO ==========");
        do {
            System.out.println(" 1. Registrar animal");
            System.out.println(" 2. Mostrar todos los animales");
            System.out.println(" 3. Buscar animal por ID");
            System.out.println(" 4. Buscar animal por nombre");
            System.out.println(" 5. Modificar información de un animal");
            System.out.println(" 6. Eliminar animal");
            System.out.println(" 7. Escuchar sonidos");
            System.out.println(" 8. Clasificar animales por tipo");
            System.out.println(" 9. Clasificar animales por capacidad");
            System.out.println(" 10. Ejecutar actividad de un animal");
            System.out.println(" 11. Alimentar animal");
            System.out.println(" 12. Permitir descansar a un animal");
            System.out.println(" 13. Duplicar animal");
            System.out.println(" 14. Mostrar animales con varias capacidades");
            System.out.println(" 15. Mostrar estadísticas");
            System.out.println(" 0. Salir");
            System.out.print("Seleccione una opción: ");
            opc = sc.nextInt();
            sc.nextLine();
            switch (opc){
                case 1:{

                    int opc1;
                    do {
                        System.out.println("- Registro de animales");
                        System.out.println("Selecione tipo de animal:");
                        System.out.println(" 1. Ave");
                        System.out.println(" 2. Invertebrado");
                        System.out.println(" 3. Mamífero");
                        System.out.println(" 4. Pez");
                        System.out.println(" 5. Reptil");
                        System.out.println(" 0. Salir");
                        System.out.print(" Seleccione una opción: ");
                        opc1 = sc.nextInt();
                        sc.nextLine();
                        switch (opc1){
                            case 1:{

                                int opc2;
                                do {
                                    System.out.println("Selecione tipo de animal:");
                                    System.out.println(" 1. Águila");
                                    System.out.println(" 2. Avestruz");
                                    System.out.println(" 3. Cisne");
                                    System.out.println(" 4. Flamenco");
                                    System.out.println(" 5. Ganso");
                                    System.out.println(" 6. Pato");
                                    System.out.println(" 7. Pelícano");
                                    System.out.println(" 8. Pinguino");
                                    System.out.println(" 0. Salir");
                                    System.out.print(" Seleccione una opción: ");
                                    opc2 = sc.nextInt();
                                    sc.nextLine();
                                    switch (opc2){
                                        case 1:{
                                            System.out.println("--- Águila");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            System.out.print("Ingrese la envergadura de las alas: ");
                                            double envergadura = sc.nextDouble();
                                            sc.nextLine();
                                            Aguila animal = new Aguila(cantidad, edad, nombre, peso, envergadura);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Aguila registrada con ID " + animal.getId());
                                                animal.mostrarInfo();
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 2:{
                                            System.out.println("--- Avestruz");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            System.out.print("Ingrese la envergadura de las alas: ");
                                            double envergadura = sc.nextDouble();
                                            sc.nextLine();
                                            Avestruz avestruz= new Avestruz(cantidad, edad, nombre, peso, envergadura);
                                            if (parqueFauna.registrar(avestruz)) {
                                                System.out.println("Avestruz registrada con ID " + avestruz.getId());
                                                avestruz.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 3:{
                                            System.out.println("--- Cisne");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            System.out.print("Ingrese la envergadura de las alas: ");
                                            double envergadura = sc.nextDouble();
                                            sc.nextLine();
                                            Cisne cisne = new Cisne(cantidad, edad, nombre, peso, envergadura);
                                            if (parqueFauna.registrar(cisne)) {
                                                System.out.println("Cisne registrado con ID " + cisne.getId());
                                                cisne.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 4:{
                                            System.out.println("--- Flamenco");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            System.out.print("Ingrese la envergadura de las alas: ");
                                            double envergadura = sc.nextDouble();
                                            sc.nextLine();
                                            Flamenco flamenco = new Flamenco(cantidad, edad, nombre, peso, envergadura);
                                            if (parqueFauna.registrar(flamenco)) {
                                                System.out.println("Flamenco registrado con ID " + flamenco.getId());
                                                flamenco.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 5:{
                                            System.out.println("--- Ganso");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            System.out.print("Ingrese la envergadura de las alas: ");
                                            double envergadura = sc.nextDouble();
                                            sc.nextLine();
                                            Ganso ganso = new Ganso(cantidad, edad, nombre, peso, envergadura);
                                            if (parqueFauna.registrar(ganso)) {
                                                System.out.println("Ganso registrado con ID " + ganso.getId());
                                                ganso.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 6:{
                                            System.out.println("--- Pato");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            System.out.print("Ingrese la envergadura de las alas: ");
                                            double envergadura = sc.nextDouble();
                                            sc.nextLine();
                                            Pato pato = new Pato(cantidad, edad, nombre, peso, envergadura);
                                            if (parqueFauna.registrar(pato)) {
                                                System.out.println("Pato registrado con ID " + pato.getId());
                                                pato.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 7:{
                                            System.out.println("--- Pelicano");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            System.out.print("Ingrese la envergadura de las alas: ");
                                            double envergadura = sc.nextDouble();
                                            sc.nextLine();
                                            Pelicano pelicano = new Pelicano(cantidad, edad, nombre, peso, envergadura);
                                            if (parqueFauna.registrar(pelicano)) {
                                                System.out.println("Pelicano registrado con ID " + pelicano.getId());
                                                pelicano.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 8:{
                                            System.out.println("--- Pinguino");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            System.out.print("Ingrese la envergadura de las alas: ");
                                            double envergadura = sc.nextDouble();
                                            sc.nextLine();
                                            Pinguino pinguino= new Pinguino(cantidad, edad, nombre, peso, envergadura);
                                            if (parqueFauna.registrar(pinguino)) {
                                                System.out.println("Pinguino registrado con ID " + pinguino.getId());
                                                pinguino.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 0:{
                                            System.out.println("Volviendo!");
                                            break;
                                        }
                                        default:{
                                            System.out.println("[ERROR]: Ingrese una opción valida!");
                                        }
                                    }
                                } while (opc2 != 0);
                                break;

                            }
                            case 2:{

                                int opc2;
                                do {
                                    System.out.println("Selecione tipo de animal:");
                                    System.out.println(" 1. Pulpo");
                                    System.out.println(" 0. Salir");
                                    System.out.print(" Seleccione una opción: ");
                                    opc2 = sc.nextInt();
                                    sc.nextLine();
                                    switch (opc2){
                                        case 1:{
                                            System.out.println("--- Pulpo");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            System.out.print("Ingrese la cantidad de extremidades: ");
                                            int extremidades = sc.nextInt();
                                            sc.nextLine();
                                            Pulpo animal = new Pulpo(cantidad, edad, nombre, peso, extremidades);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Pulpo registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 0:{
                                            System.out.println("Volviendo!");
                                            break;
                                        }
                                        default:{
                                            System.out.println("[ERROR]: Ingrese una opción valida!");
                                        }
                                    }
                                } while (opc2 != 0);
                                break;

                            }
                            case 3:{

                                int opc2;
                                do {
                                    System.out.println("Selecione tipo de animal:");
                                    System.out.println(" 1. Ardilla");
                                    System.out.println(" 2. Castor");
                                    System.out.println(" 3. Delfin");
                                    System.out.println(" 4. Elefante");
                                    System.out.println(" 5. Foca");
                                    System.out.println(" 6. Gato");
                                    System.out.println(" 7. Guepardo");
                                    System.out.println(" 8. Hipopotamo");
                                    System.out.println(" 9. Koala");
                                    System.out.println(" 10. Lobo");
                                    System.out.println(" 11. Mono");
                                    System.out.println(" 12. Murcielago");
                                    System.out.println(" 13. Nutria");
                                    System.out.println(" 14. Orca");
                                    System.out.println(" 15. Perro");
                                    System.out.println(" 0. Salir");
                                    System.out.print(" Seleccione una opción: ");
                                    opc2 = sc.nextInt();
                                    sc.nextLine();
                                    switch (opc2){
                                        case 1:{
                                            System.out.println("--- Ardilla");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Ardilla animal = new Ardilla(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Ardilla registrada con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 2:{
                                            System.out.println("--- Castor");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Castor animal = new Castor(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Castor registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 3:{
                                            System.out.println("--- Delfin");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Delfin animal = new Delfin(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Delfin registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 4:{
                                            System.out.println("--- Elefante");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Elefante animal = new Elefante(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Elefante registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 5:{
                                            System.out.println("--- Foca");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Foca animal = new Foca(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Foca registrada con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 6:{
                                            System.out.println("--- Gato");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Gato animal = new Gato(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Gato registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 7:{
                                            System.out.println("--- Guepardo");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Guepardo animal = new Guepardo(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Guepardo registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 8:{
                                            System.out.println("--- Hipopotamo");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Hipopotamo animal = new Hipopotamo(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Hipopotamo registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 9:{
                                            System.out.println("--- Koala");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Koala animal = new Koala(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Koala registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 10:{
                                            System.out.println("--- Lobo");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Lobo animal = new Lobo(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Lobo registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 11:{
                                            System.out.println("--- Mono");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Mono animal = new Mono(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Mono registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 12:{
                                            System.out.println("--- Murcielago");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Murcielago animal = new Murcielago(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Murcielago registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 13:{
                                            System.out.println("--- Nutria");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Nutria animal = new Nutria(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Nutria registrada con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 14:{
                                            System.out.println("--- Orca");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Orca animal = new Orca(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("orca registrada con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 15:{
                                            System.out.println("--- Perro");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de pelaje: ");
                                            String pelaje = sc.nextLine();
                                            Perro animal = new Perro(cantidad, edad, nombre, peso, pelaje);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Perro registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 0:{
                                            System.out.println("Volviendo!");
                                            break;
                                        }
                                        default:{
                                            System.out.println("[ERROR]: Ingrese una opción valida!");
                                        }
                                    }
                                } while (opc2 != 0);
                                break;
                            }
                            case 4:{

                                int opc2;
                                do {
                                    System.out.println("Selecione tipo de animal:");
                                    System.out.println(" 1. Tiburon");
                                    System.out.println(" 0. Salir");
                                    System.out.print(" Seleccione una opción: ");
                                    opc2 = sc.nextInt();
                                    sc.nextLine();
                                    switch (opc2){
                                        case 1:{
                                            System.out.println("--- Tiburon");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            sc.nextLine();
                                            System.out.print("Ingrese el tipo de agua: ");
                                            String tipoAgua = sc.nextLine();
                                            Tiburon animal = new Tiburon(cantidad, edad, nombre, peso, tipoAgua);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Tiburon registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 0:{
                                            System.out.println("Volviendo!");
                                            break;
                                        }
                                        default:{
                                            System.out.println("[ERROR]: Ingrese una opción valida!");
                                        }
                                    }
                                } while (opc2 != 0);
                                break;

                            }
                            case 5:{

                                int opc2;
                                do {
                                    System.out.println("Selecione tipo de animal:");
                                    System.out.println(" 1. Cocodrilo");
                                    System.out.println(" 2. Tortuga Terrestre");
                                    System.out.println(" 0. Salir");
                                    System.out.print(" Seleccione una opción: ");
                                    opc2 = sc.nextInt();
                                    sc.nextLine();
                                    switch (opc2){
                                        case 1:{
                                            System.out.println("--- Cocodrilo");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            System.out.print("Ingrese la temperatura coporal: ");
                                            double temperatura = sc.nextDouble();
                                            sc.nextLine();
                                            Cocodrilo animal = new Cocodrilo(cantidad, edad, nombre, peso, temperatura);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Cocodrilo registrado con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;
                                        }
                                        case 2:{

                                            System.out.println("--- Tortuga Terrestre");
                                            System.out.print("Ingrese el nombre: ");
                                            String nombre = sc.nextLine();
                                            System.out.print("Ingrese la edad: ");
                                            int edad = sc.nextInt();
                                            System.out.print("Ingrese el peso: ");
                                            double peso = sc.nextDouble();
                                            System.out.print("Ingrese la cantidad de alimentos: ");
                                            int cantidad = sc.nextInt();
                                            System.out.print("Ingrese la temperatura coporal: ");
                                            double temperatura = sc.nextDouble();
                                            sc.nextLine();
                                            TortugaTerrestre animal = new TortugaTerrestre(cantidad, edad, nombre, peso, temperatura);
                                            if (parqueFauna.registrar(animal)) {
                                                System.out.println("Tortuga Terrestre registrada con ID " + animal.getId());
                                                animal.mostrarInfo();;
                                            } else {
                                                System.out.println("[ERROR]: No se pudo registrar el animal.");
                                            }
                                            break;

                                        }
                                        case 0:{
                                            System.out.println("Volviendo!");
                                            break;
                                        }
                                        default:{
                                            System.out.println("[ERROR]: Ingrese una opción valida!");
                                        }
                                    }
                                } while (opc2 != 0);
                                break;

                            }
                            case 0:{
                                System.out.println("Volviendo!");
                                break;
                            }
                            default:{
                                System.out.println("[ERROR]: Ingrese una opción valida!");
                            }
                        }
                    } while (opc1 != 0);
                    break;

                }
                case 2:{

                    System.out.println("- Mostrar todos los animales registrados");
                    parqueFauna.mostrarAnimales();
                    break;

                }
                case 3:{

                    System.out.println("- Buscar animal por ID");
                    System.out.print("Ingrese el ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    parqueFauna.animalPorID(id);
                    break;

                }
                case 4:{

                    System.out.println("- Buscar animal por ID");
                    System.out.print("Ingrese el nombre:");
                    String nombre = sc.nextLine();
                    parqueFauna.animalPorNombre(nombre);
                    break;

                }
                case 5:{

                    System.out.println("- Modificar animal por ID");
                    System.out.print("Ingrese el ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    parqueFauna.modificarAnimal(id);
                    break;

                }
                case 6:{

                    System.out.println("- Eliminar animal por ID");
                    System.out.print("Ingrese el ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    parqueFauna.eliminarAnimal(id);
                    break;

                }
                case 7:{

                    System.out.println("- Escuchar sonido");
                    parqueFauna.escucharSonidos();
                    break;

                }
                case 8:{

                    parqueFauna.animalesPorTipo();
                    break;

                }
                case 9:{

                    parqueFauna.animalesPorCapacidad();
                    break;

                }
                case 10: {

                    System.out.println("- Ejecutar actividad de un animal por ID");
                    System.out.print("Ingrese el ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    parqueFauna.actividadAnimal(id);
                    break;

                }
                case 11:{

                    System.out.println("- Alimentar animal por ID");
                    System.out.print("Ingrese el ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    parqueFauna.alimentarAnimal(id);
                    break;

                }
                case 12:{

                    System.out.println("- Permitir descansar a un animal por ID");
                    System.out.print("Ingrese el ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    parqueFauna.descansarAnimal(id);
                    break;

                }
                case 13:{

                    System.out.println("- Duplicar animal por ID");
                    System.out.print("Ingrese el ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    parqueFauna.duplicarAnimal(id);
                    break;

                }
                case 14:{

                    System.out.println("- Mostrar animales con varias capacidades");
                    parqueFauna.animalVariasCapacidades();
                    break;

                }
                case 15:{
                    System.out.println("- Mostrar estadísticas");
                    parqueFauna.mostrarEstadisticas();
                    break;
                }
                case 0:{

                    System.out.println("Saliendo!");
                    break;

                }
                default:{

                    System.out.println("[ERROR]: Ingrese una opcion valida!");
                    break;

                }
            }
        } while (opc != 0);
        parqueFauna.mostrarAnimales();

    }

}

