import java.util.Scanner;
public class Salario {
    private static String extras;
    public static void main(String[] args){
        Scanner scanner = new Scanner (System.in);
        Integer horas;
        Integer horasExtras;
        Integer salario;
        final Integer HORA = 25 ;
        final Integer HORAEXTRA = 35 ;
        System.out.println("Ingrese la cantidad de horas trabajadas: ");
        horas = scanner.nextInt();
        System.out.println("Realizo horas extras: si/no ");
        String extras = scanner.next();
            if(extras.equalsIgnoreCase("si")){
                System.out.println("Cuantas horas extras trabajo: ");
                horasExtras = scanner.nextInt();
                salario = horas * HORA + horasExtras * HORAEXTRA;
                System.out.println("Su salario es de: " + salario);
        } else {
        salario = horas * HORA;
        System.out.println("Su salario es de: " + salario);
        

}
        System.out.println("Fin del programa.");
    }
    
}
