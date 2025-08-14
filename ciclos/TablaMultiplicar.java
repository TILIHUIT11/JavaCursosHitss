package ciclos;

public class TablaMultiplicar {
    public static void main(String[] args) {
        int numero = 9;
        for(int i = 1; i<= 10; i++) {
            for (int t = 0; t <= 10; t++)
            System.out.println(i + " X " + t + " = " + i * t);
            System.out.println();
        }
        
    }
}
