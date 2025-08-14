package sintaxis;

public class Operadores {
    public static void main(String[] args) {
        //Operadores aritmeticos
        int a = 11, b = 5;
        double c = 11.11;

        System.out.println("La suma es: " + (a + b));
        System.out.println("La Multiplicacion es: " + (a * b));
        System.out.println("La Resta es: " + (a - b));
        System.out.println("La Divison es: " + (a / b));
        System.out.println("El Modulo es: " + (a % b));
        System.out.println("La Expresion es : " + (a + b * b / 2 % b -a));

        //Operadores de asignacion
        a += b + 2; //a = a + b + 2;
        System.out.println(a);

        a -= 5; // a = a -5
        System.out.println(a);

        a *= 2; // a = a * 2;
        System.out.println(a);

        a /= b; // a = a /b;
        System.out.println(a);

        a %= 4; // a = a % 4;
        System.out.println(a);


        //Operadores Relacionales o de comparacion

        System.out.println("Operador Igual que: " + (a == b));
        System.out.println("Operador Diferente de: " + (a != b));
        System.out.println("Operador Mayor que: " + (a > b));
        System.out.println("Operador Menor que: " + (a < b));
        System.out.println("Operador Mayor o Igual que: " + (a >= b));
        System.out.println("Operador Menor o Igual que: " + (a <= b));


        //Operadores Logicos (AND, OR, NOT logico)
        //AND (&&)
        //true && true = true
        //true && false = false
        //false && true = false
        //false && false = false

        //OR (||)
        //true || true = true
        //true || false = true
        //false || true = true
        //false || false = false

        //NOT (!)
        // !true = false
        // !false = true
        System.out.println("El operador logico AND es: " + ((a != b) && !(a <= b)));
        System.out.println("El operador logico OR es: " + ((a != b) || (a >= b)));
        System.out.println("El operador logico NOT es: " + (!(a != b)));

        //Operadores ++ y --
        int x = 5, y = 5;
        System.out.println("Pre Incremento: " + (++x));
        System.out.println("Post Incremento: " + (x++));
        System.out.println("El valor X es: " + x);
        System.out.println("Pre Decremento: " + (--y));
        System.out.println("Post Decremento: " + (y--));
        System.out.println("El valor de Y es: " + y);


    }

    
    

    
}
