package code;

import java.util.Scanner;

public class TablaMultiplicar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese un número entero positivo: ");
        int numero = sc.nextInt();
        
        if(numero > 0) {
            System.out.println("\n=== TABLA DEL " + numero + " ===");
            for(int i = 1; i <= 10; i++) {
                int resultado = numero * i;
                System.out.println(numero + " x " + i + " = " + resultado);
            }
        } else {
            System.out.println("Error: Debe ingresar un número positivo");
        }
        
        sc.close();
    }
}