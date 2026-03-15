package code;

import java.util.Scanner;

public class CalculadoraCalorias {
    public static void main(String[] args) {
        final int CALORIAS_RECOMENDADAS = 2000;
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("¿Cuántas comidas hizo en el día?: ");
        int numeroComidas = scanner.nextInt();
        
        while (numeroComidas <= 0) {
            System.out.print("Por favor, ingrese un número válido de comidas: ");
            numeroComidas = scanner.nextInt();
        }
        
        int totalCalorias = 0;
        
        for (int i = 1; i <= numeroComidas; i++) {
            System.out.print("Ingrese las calorías de la comida #" + i + ": ");
            int caloriasComida = scanner.nextInt();
            
            while (caloriasComida < 0) {
                System.out.print("Las calorías no pueden ser negativas. Ingrese nuevamente: ");
                caloriasComida = scanner.nextInt();
            }
            
            totalCalorias += caloriasComida;
        }
        
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Total de calorías consumidas: " + totalCalorias);
        System.out.println("Calorías recomendadas: " + CALORIAS_RECOMENDADAS);
        
        if (totalCalorias < CALORIAS_RECOMENDADAS) {
            int diferencia = CALORIAS_RECOMENDADAS - totalCalorias;
            System.out.println("Estás por debajo de la recomendación diaria. Te faltaron " + diferencia + " calorías.");
        } else if (totalCalorias == CALORIAS_RECOMENDADAS) {
            System.out.println("¡Perfecto! Estás en el rango exacto de la recomendación diaria.");
        } else {
            int exceso = totalCalorias - CALORIAS_RECOMENDADAS;
            System.out.println("Has superado la recomendación diaria por " + exceso + " calorías.");
        }
        
        scanner.close();
    }
}