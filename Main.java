import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Hola, ingrese su nombre. ");

        String user = scanner.nextLine();

        System.out.print ("Hola " + user + ", ahora, ingrese su edad.");

        Integer edad = scanner.nextInt();

        System.out.print("Tu edad es " + edad + ", Bienvenido " + user);
     }


}