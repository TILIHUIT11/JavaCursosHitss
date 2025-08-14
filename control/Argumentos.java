package control;

public class Argumentos {
    public static void main(String[] args) {
        String username, password;
        System.out.println("Argumento 1: " + args[0]);
        System.out.println("Argumento 2: " + args[1]);
        username = args[0];
        password = args[1];

        if (username.equals("jose") && password.equals("123456")) {
            System.out.println("Ingreso correctamente");
        }else {
            System.out.println("Usuario o Password Incorrecto");
        }
    }
}
