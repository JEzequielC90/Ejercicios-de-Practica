import java.util.Scanner;
public class IfElsePromo {

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    Integer precio;
    Integer promoUno = 2000;
    Integer descuentoUno;
    Integer promoDos = 5000;
    Integer descuentoDos;

    System.out.println("Ingrese el precio.");

    precio = scanner.nextInt();

    if ( precio > promoDos){
        descuentoDos = (precio * 80)/100;
        System.out.println("El precio con descuento del 20% es de " + descuentoDos);
    } else if (precio <= promoUno){
        System.out.println("El precio es " + precio);
    } else if (precio > promoUno){
        descuentoUno = (precio * 90)/100;
        System.out.println("El precio con su descuento del 10% es de " + descuentoUno);
    }
}       
}
