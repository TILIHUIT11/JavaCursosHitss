package control;

public class Multiplos {
    public static void main(String[] args) {
        //Comprobar si el numero dado es multiplo de 3 o 5 o Ambos
        //10 --> multiplo de 5
        //12 --> multiplo de 3
        //15 --> multipo de 3 y 5
        int numero = 22;
        if(numero % 3 == 0 && numero % 5 == 0){
            System.out.println("El numero " + numero + " es multiplo de 3 y 5");
        }else if (numero % 3 == 00 ){
            System.out.println("El numero " + numero + " es multiplo de 3");
        }else if (numero % 5 == 0) {
            System.out.println("El numero " + numero + " es multiplo de 5");
        }else {
            System.out.println("El numero " + numero + " no es multiplo de 3 o 5");
        }


    }
}
