/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculodescuento;

/**
 *
 * @author NATHALIA BARREIRO
 */
import java.util.Scanner;
public class CalculoDescuento {
    
    // Método que calcula el descuento con porcentaje dado
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100);
    }

    // Método sobrecargado que aplica un 10% por defecto
    public static double calcularDescuento(double montoTotal) {
        return calcularDescuento(montoTotal, 10); // Llama al otro método con 10%
    }

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("=== CÁLCULO DE DESCUENTOS ===");
            
            // --- Primer cálculo: usando el 10% por defecto ---
            System.out.print("Ingresa el monto de la primera compra: ");
            double monto1 = scanner.nextDouble();
            
            double descuento1 = calcularDescuento(monto1);
            double montoFinal1 = monto1 - descuento1;
            
            System.out.println("\nCompra 1 (10% por defecto):");
            System.out.println("Monto original: $" + monto1);
            System.out.println("Descuento aplicado: $" + descuento1);
            System.out.println("Monto final a pagar: $" + montoFinal1);
            
            // --- Segundo cálculo: usando porcentaje ingresado por el usuario ---
            System.out.print("\nIngresa el monto de la segunda compra: ");
            double monto2 = scanner.nextDouble();
            
            System.out.print("Ingresa el porcentaje de descuento que quieres aplicar: ");
            double porcentaje = scanner.nextDouble();
            
            double descuento2 = calcularDescuento(monto2, porcentaje);
            double montoFinal2 = monto2 - descuento2;
            
            System.out.println("\nCompra 2 (descuento personalizado):");
            System.out.println("Monto original: $" + monto2);
            System.out.println("Descuento aplicado (" + porcentaje + "%): $" + descuento2);
            System.out.println("Monto final a pagar: $" + montoFinal2);
        }
        
    }
    
}
