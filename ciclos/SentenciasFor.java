package ciclos;

public class SentenciasFor {
    public static void main(String[] args) {
        //Imprimir los numeros enteros del 1 al 10 secuencialmente
        int i;
        for(i = 1; i<=10; i++){
            System.out.println(i);

        }

        
        for(int t = 1; t<=10; t++){
            if (t == 5) {
                //Break: Termina o corta el flujo de las iteraciones 
                System.out.println("Termino las iteraciones, con el valor de T: " + t);
                break;
            }
            System.out.println(t);
        }


        for(int u = 1; u<=10; u++){
            if (u == 5) {
                //Break: Termina o corta el flujo de las iteraciones
                //Continue: omite el valor que cumple la condicion
                System.out.println("Omite el valor de U: " + u);
                continue;
            }
            System.out.println(u);
        }



    }
}
