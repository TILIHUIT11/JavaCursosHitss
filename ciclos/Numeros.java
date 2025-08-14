package ciclos;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Numeros {
    public static void main(String[] args) {
        //hacer la suma de numeros enteros mientras, el numero ingresado no sea 0 (cero) e imprimir la suma
        Scanner scan = new Scanner(System.in);
        int numero, suma = 0, total = 0; //acumulador, contadores, banderas
        double promedio;

        total ++;
        System.out.print("Ingresa un numero: ");
        numero = scan.nextInt();

        while (numero !=0) {
            suma += suma + numero;
            System.out.print("Ingresa un nuevo numero: ");
            numero = scan.nextInt();
            
        }
        System.out.println("La suma es: " + suma);
        if (total > 0) {
            //Utilizando el metodo PrintLn("Formateo", objeto)
            //String.format("Formateo", objeto)
            //DecimalFormat --> solo es para numeros
            System.out.printf("Promedio: %,.2f\n", suma / (double) total);
            System.out.printf(String.format("Promedio: %,.2f\n", suma / (double) total));
            DecimalFormat df = new DecimalFormat("#,###.00");
            System.out.println("Promedio: " + df.format(suma / (double) total));
        }else {
            System.out.println("No hay numeros");
        }
        scan.close();

    }
}
