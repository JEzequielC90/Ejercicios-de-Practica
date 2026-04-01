import java.util.Scanner;

public class Ejercicio2 {
    
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Integer producto;
        Integer productoFinal;
        Integer ganancia;
        Integer impuesto1;
        Integer impuesto2;
        Integer impuesto3;
        Integer porcentajeImpuesto1;
        Integer valorImpuesto1;
        Integer porcentajeImpuesto2;
        Integer valorImpuesto2;
        Integer porcentajeImpuesto3;
        Integer valorImpuesto3;
        Integer porcentajeGanancia;
        Integer valorGanancia;
        final Integer PORCIENTO = 100;
        final Integer UNO = 1;

        System.out.println("Ingrese el valor del producto adquirido: ");
        producto = scanner.nextInt();

        System.out.println("Ingrese el porcentaje de ganancia que desea en el producto como numero entero: ");
        ganancia = scanner.nextInt();

        System.out.println("Ingrese el valor del primer impuesto en numero entero, si es que lo hay, sino coloque 0 (cero): ");
        impuesto1 = scanner.nextInt();
        
        System.out.println("Ingrese el valor del segundo impuesto en numero entero, si es que lo hay, sino coloque 0 (cero): ");
        impuesto2 = scanner.nextInt();
        
        System.out.println("Ingrese el valor del tercer impuesto en numero entero, si es que lo hay, sino coloque 0 (cero): ");
        impuesto3 = scanner.nextInt();

        porcentajeGanancia = ganancia / PORCIENTO;

        valorGanancia = (producto * porcentajeGanancia) + UNO;

        porcentajeImpuesto1 = impuesto1 / PORCIENTO;

        valorImpuesto1 = (porcentajeImpuesto1 * producto) + UNO;

        porcentajeImpuesto2 = impuesto2 / PORCIENTO;

        valorImpuesto2 = (porcentajeImpuesto2 * producto) + UNO;

        porcentajeImpuesto3 = impuesto3 / PORCIENTO;

        valorImpuesto3 = (porcentajeImpuesto3 * producto) + UNO;

        productoFinal = producto + valorGanancia + valorImpuesto1 + valorImpuesto2 + valorImpuesto3;

        System.out.println("El valor del producto que ingreso es: " + producto + " \n Su ganancia es de: " + valorGanancia + "\n El valor del primer impuesto es: " + valorImpuesto1 + " \n El valor del segundo impuesto es: " + valorImpuesto2 + " \n El valor del tercer impuesto es: " + valorImpuesto3 + " \n El valor final a la venta del producto es: " + productoFinal );

        scanner.close();
    }
}
