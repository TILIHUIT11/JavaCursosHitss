package control;

import java.util.Scanner;

public class Caracteres {
    public static void main(String[] args) {
        //Saber si un caracter dado por el usuario es una letra, un numero o un caracter especial
        //Si es una letra decir si es vocal o consonante

        Scanner scan = new Scanner(System.in);
        char carcacter;
        System.out.print("Ingresa el Caracter: ");
        carcacter = scan.next().charAt(0);
        if (Character.isLetter(carcacter)) {
            //Es vocal o consonante
            char c = Character.toLowerCase(carcacter);
            switch (c) {
                case 'a','e','i','o','u' ->
                System.out.println("El Caracter : " + carcacter + " es una Vocal");
                default -> System.out.println("El Caracter: " + carcacter + " es una Constante");
            }
            
        } else if (Character.isDigit(carcacter)) {
            //Si es un numero

            System.out.println("El caracter " + carcacter +  " es un Numero");
            
        } else {
            System.out.println("El caracter " + carcacter +  " es un Caracter Especial");
        }

    }
}
