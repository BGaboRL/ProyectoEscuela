package main;

import entity.Alumnos;
import implementacion.LogicaMetodos;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lectura = null;
        String matricula;
        String nombre;
        long numCel;
        int edad, menuPrinc;

        Alumnos alumno;
        LogicaMetodos imp = new LogicaMetodos();
        do {
            System.out.println("Menu principal");
            System.out.println("1. Alta");
            System.out.println("2. Mostrar");
            System.out.println("3. Buscar");
            System.out.println("4. Editar");
            System.out.println("5. Eliminar");
            System.out.println("6. Salir");

            lectura = new Scanner(System.in);
            menuPrinc = lectura.nextInt();

            switch (menuPrinc){
                case 1:
                    System.out.println("Ingresa la matricula");
                    lectura = new Scanner(System.in);
                    matricula = lectura.nextLine();

                    System.out.println("Ingresa el nombre");
                    lectura = new Scanner(System.in);
                    nombre = lectura.nextLine();

                    System.out.println("Ingresa el numero de celular");
                    lectura = new Scanner(System.in);
                    numCel = lectura.nextInt();

                    System.out.println("Ingresa la edad");
                    lectura = new Scanner(System.in);
                    edad = lectura.nextInt();

                    //Crear objeto
                    alumno = new Alumnos(matricula, nombre, numCel, edad);

                    //Agregar al hasmap
                    imp.guardar(alumno);
                    System.out.println("Se guardo!");
                    break;
                case 2:
                    imp.mostrar();
                    break;
                case 3:
                    System.out.println("Ingrese la matricula a buscar");
                    lectura = new Scanner(System.in);
                    matricula = lectura.nextLine();

                    //Buscar
                    alumno = imp.buscar(matricula);
                    System.out.println("Se encontró el registro " + alumno);
                    break;
                case 4:
                    System.out.println("Ingrese la matricula");
                    lectura = new Scanner(System.in);
                    matricula = lectura.nextLine();

                    //Buscar
                    alumno = imp.buscar(matricula);
                    System.out.println("Se encontró el registro " + alumno);

                    //Editar numero de celular
                    System.out.println("Ingresa el nuevo numero de celular");
                    lectura = new Scanner(System.in);
                    numCel = lectura.nextInt();
                        //Actualizar el objeto
                    alumno.setNumCel(numCel);
                        //Actualizar el hasmap
                    imp.editar(alumno);
                    System.out.println("Se edito!");
                    break;
                case 5:
                    System.out.println("Ingresa la matricula a eliminar");
                    lectura = new Scanner(System.in);
                    matricula = lectura.nextLine();

                    //Eliminar
                    imp.eliminar(matricula);
                    System.out.println("Se elimino");
                    break;
            }
        }while (menuPrinc != 6);
    }
}
