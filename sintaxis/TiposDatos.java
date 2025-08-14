package sintaxis;

public class TiposDatos {
    static int altura;

    public static void main(String[] args) {
        int edad;
      //  System.out.println("Altura: " + altura);
      TiposDatos objeto = new TiposDatos();
      //objeto.altura = 56;
      objeto.saludar();

      TiposDatos obj = new TiposDatos();
      obj.altura = 60;
      obj.saludar();


    }

    public void saludar(){
        int edad;
        edad = 26;
        System.out.println("Edad es: " + edad);
        System.out.println("Altura es: " + altura);
    }
}
