import java.util.Scanner;

public class Condiciones {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Integer edad;

        System.out.println("Ingrese su edad para ingresar: ");

        edad = scanner.nextInt();
            System.out.println("Tiene entrada: ");
            boolean entrada = scanner.nextBoolean();

        if ( edad >= 18 & entrada == true ){
            System.out.println("Puede ingresar");

        }
            
        System.out.println("Fin del programa");
    }
    
}
