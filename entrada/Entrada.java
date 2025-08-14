package entrada;

import java.util.Scanner;

public class Entrada {
    public static void main(String[] args) {
        //Crear objetos
        //NombreClase nombreObjeto;
        Scanner consola = new Scanner(System.in);

        String nombre;
        int edad;
        double estatura;
        long telefono;

        System.out.print("Ingresa tu nombre: ");
        nombre = consola.nextLine();
        System.out.print("Ingresa tu edad: ");
        edad = consola.nextInt();
        System.out.print("Ingresa tu estatura: ");
        estatura = consola.nextDouble();
        System.out.print("Ingresa tu telefono: ");
        telefono = consola.nextLong();

        System.out.println("Hola buenas tardes: " + nombre + " Tienes " + edad + " años " + " mides " + estatura + " y tu telefono es " + telefono);
        consola.close();

    }
}
