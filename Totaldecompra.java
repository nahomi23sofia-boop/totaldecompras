
package totaldecompra;

import java.util.Scanner;

public class Totaldecompra {
    public static double totaldecompra(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
    }
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        double precio;
        int cantidad;
        double resultado;

        System.out.print("Ingrese el precio del producto: ");
        precio = scanner.nextDouble();

        System.out.print("Ingrese la cantidad: ");
        cantidad = scanner.nextInt();

        
        resultado = totaldecompra(precio, cantidad);


        System.out.print("El total a pagar es: " + resultado);
        System.out.println();
    }
}

