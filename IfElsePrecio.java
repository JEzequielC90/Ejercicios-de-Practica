import java.util.Scanner;

public class IfElsePrecio {

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    Integer precio;

    System.out.println("Ingrese el precio.");

    precio = scanner.nextInt();

    if ( precio > 5000){
        precio = (precio * 80)/100;
        System.out.println("El precio con descuento del 20% es de " + precio);
    } else if (precio < 2001){
        System.out.println("El precio es " + precio);
    } else if (precio > 2000){
        precio = (precio * 90)/100;
        System.out.println("El precio con su descuento del 10% es de " + precio);
    }
}       
}
