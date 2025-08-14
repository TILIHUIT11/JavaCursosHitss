package entrada;

public class Cadenas {
    public static void main(String[] args) {
        String nombre1 = "Jose AlejandRO Carcamo Tilihuit";
        String nombre2 = "Hola prueba Jose AlejandRO Carcamo Tilihuit Curso de Java Hitss pruebas hellow";

        System.out.println("Saber la longitud: " + nombre1.length());
        System.out.println("Comparar una o mas cadenas usando (==): " + (nombre1 == nombre2)); //No es recomendable en Objetos
        System.out.println("Comparar una o mas cadenas usando (equals): " + nombre1.equals(nombre2));
        System.out.println("equalsIgnoreCase(String b): " + nombre1.equalsIgnoreCase(nombre2)); //No distinge entre mayusculas y minusculas
        System.out.println("Normal xD: " + nombre1);
        System.out.println("Eliminar espacios en blanco: " + nombre1.trim());

        System.out.println("Caracter de indices: " + nombre2.charAt( 4));
        System.out.println("Devuelve el ultimo Caracter: " + nombre2.charAt(nombre2.length() -1));

        //Extraer subcadenas
        System.out.println("Extraer (cortar una cadena) xD: " + nombre2.substring(5,11));
        System.out.println("Solo tiene un parametro (Inicia donde le indicas): " + nombre2.substring(5));
        System.out.println("Verficar si un caracter se encuentra en esa cadena de Inicio a Fin: " + nombre2.indexOf("p"));
        System.out.println("Verficar si un caracter se encuentra en esa cadena de Fin a Inicio: " + nombre2.lastIndexOf("p"));
        System.out.println("Cuando inicia con algo en especifico: " + nombre2.startsWith("Hola"));
        System.out.println("Cuando termina con algo en especifico: " + nombre2.endsWith("hellow"));
    }
}
