import java.util.Scanner;

public class ValidadorPerfilUsuario {


    //clase para los tipos de datos
    public static class Usuario {

        static String nombreUsuario;
        static int edad;
        static double saldoCuenta;
        static boolean esPremium;


        //metodo que captura estos datos
        public static void datos() {

            Scanner scanner = new Scanner(System.in);

            System.out.println("Ingrese su nombre por favor: ");
            nombreUsuario = scanner.nextLine();
            System.out.println("Usuario: " + nombreUsuario);

            System.out.println("Ingrese su edad: ");
            edad = scanner.nextInt();
            System.out.println("Usuario: " + edad);

            System.out.println("Ingrese el saldo de su cuenta: ");
            saldoCuenta = scanner.nextDouble();
            System.out.println("Saldo: " + saldoCuenta);

            scanner.nextLine();

            System.out.println("¿Es Premium? true o false ");
            esPremium = scanner.nextBoolean();
            System.out.println("Saldo: " + esPremium);


        }
    }
}