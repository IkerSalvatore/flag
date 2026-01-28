//Iker Salvatore 2 A RD
import java.util.Scanner;
public class flag {
 public static void main(String[]args){
    String usuario ="pepito";
    String password ="1234";
    boolean flag = false;
    Scanner leer = new Scanner(System.in); // aqui declare varaibles y inicialice el scanner

    System.out.println("ingresa el usuario");
    String usuario_ingresado = leer.nextLine();
    System.out.println("Ingresa la contraseña");
    String password_ingresada = leer.nextLine();
    // aqui pedi los datos y agregue otros Strings

    if (usuario_ingresado.equals( "pepito") && password_ingresada.equals("1234"))
        flag = true; {
    } if (flag == true){
        System.out.println("Bienvenido :)");
    } else {
        System.out.println("Incorrecto , el usuario es : pepito y la contraseña es 1234");
    // agregue un if para comparar y otro if para mostrar un print
    }


leer.close();

 }   
} 