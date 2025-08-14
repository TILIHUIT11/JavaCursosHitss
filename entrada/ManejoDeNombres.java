package entrada;

import java.util.Scanner;

import javax.print.DocFlavor.STRING;

public class ManejoDeNombres {
    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);

        String nombre1, nombre2, nombre3, nomConcatenado, nuevoNom1, nuevoNom2, nuevoNom3;
        System.out.print("Ingresa el nombre 1: " );
        nombre1 = consola.nextLine();
        System.out.print("Ingresa el nombre 2: ");
        nombre2 = consola.nextLine();
        System.out.print("Ingresa el nombre 3: ");
        nombre3 = consola.nextLine();
        consola.close();

        nuevoNom1 = Character.toUpperCase(nombre1.charAt(1)) + "." + nombre1.substring(nombre1.length() -2);
        nuevoNom2 = Character.toUpperCase(nombre2.charAt(1)) + "." + nombre2.substring(nombre2.length() -2);
        nuevoNom3 = Character.toUpperCase(nombre3.charAt(1)) + "." + nombre3.substring(nombre3.length() -2);
        nuevoNom3 = nombre3.toUpperCase().charAt(1) + "." + nombre3.substring(nombre3.length()-2);

        System.out.println("La cadena quedaria asi: " + nuevoNom1 + "_" + nuevoNom2 + "_" + nuevoNom3+"_");
        
    }

    
}