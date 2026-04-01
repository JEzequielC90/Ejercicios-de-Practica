import java.util.Scanner;

public class Ejercicio {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Integer horas;
        Integer precioHoras;
        Integer salario;

        System.out.println("Ingrese la cantidad de horas trabajadas: ");
        horas = scanner.nextInt();

        System.out.println("Ingrese el valor de las horas: ");
        precioHoras = scanner.nextInt();

        salario = horas * precioHoras;

        System.out.println("Su salario es: " + salario);

        scanner.close();
        
     }


}


