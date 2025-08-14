package sintaxis;

public class TiposPrimitivos {
    public static void main(String[] args) {
        //Enteros ==> byte (Tipo de referencia: Byte)
        byte enteroByte = 127;
        System.out.println("El byte es: " + enteroByte);
        System.out.println("El Valor minimo del byte es: " + Byte.MIN_VALUE);
        System.out.println("El Valor maximo del byte es: " + Byte.MAX_VALUE);

        //Enteros ==> Short (Tipo de referencia: Short)
        Short enteroShort = 32123;
        System.out.println("El short es: " + enteroShort);
        System.out.println("El Valor minimo del short es: " + Short.MIN_VALUE);
        System.out.println("El Valor maximo del short es: " + Short.MAX_VALUE);

        // Enteros ==> int (Tipo de referencia: Integer)
        int entero = 32768;
        System.out.println("El entero es: " + entero);
        System.out.println("El Valor minimo del entero es: " + Integer.MIN_VALUE);
        System.out.println("El Valor maximo del entero es: " + Integer.MAX_VALUE);

        //Enteros ==> long (Tipo de referencia: Long)
        long enteroLong = 214783648L;
        System.out.println("El Long es: " + enteroLong);
        System.out.println("El Valor minimo del Long es: " + Long.MIN_VALUE);
        System.out.println("El Valor maximo del Long es: " + Long.MAX_VALUE);


        //Punto flotante ==> float (Tipo de referencia: float)
        float numeroDecimal = 11.11F;
        System.out.println("El float es: " + numeroDecimal);
        System.out.println("El Valor minimo del float es: " + Float.MIN_VALUE);
        System.out.println("El Valor maximo del float es: " + Float.MAX_VALUE);

        //Punto flotante ==> double (Tipo de referencia: Double)
        double numeroDouble = 11.11;
        System.out.println("El Double es: " + numeroDouble);
        System.out.println("El Valor minimo del Double es: " + Double.MIN_VALUE);
        System.out.println("El Valor maximo del Double es: " + Double.MAX_VALUE);

        //Caracteres ==> char (Tipo de referencia: Character)
        char caracter = 'a';
        System.out.println("El Caracter es: " + caracter);
        System.out.println(Character.MIN_VALUE);
        System.out.println(Character.MAX_VALUE);

        //Booleanos ==> boolean (Tipo de referencia: Boolean)
        boolean esValido = true;
        System.out.println("El Boolean es: " + esValido);
        System.out.println(Boolean.TRUE);

        Boolean isLogin = true;

        //Tipo de referencia: Cadenas
        String nombre = "Alex";
        System.out.println("La cadena dice: " + nombre);
        System.out.println("La cadena dice: " + nombre.toUpperCase()); //Las convierte a mayusculas
        System.out.println("La cadena dice: " + nombre.toLowerCase()); //Las convierte a minusculas
        

        //Conversion de tipos
        int i = 100;
        System.out.println("Este es el Entero: " + i);
        double d = 100; //Conversion de forma directa
        System.out.println("Este es el Double: " + d);

        int x = (int) d; //Esta es una conversion explicita
        System.out.println("El entero es: " + x);
    }
}
