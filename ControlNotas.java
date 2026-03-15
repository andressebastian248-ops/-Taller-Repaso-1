package code;

import java.util.Scanner;

public class ControlNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("¿Cuántas notas desea registrar?: ");
        int cantidadNotas = sc.nextInt();
        
        if(cantidadNotas <= 0) {
            System.out.println("Error: Debe registrar al menos una nota");
        } else {
            double sumaNotas = 0;
            
            for(int i = 1; i <= cantidadNotas; i++) {
                System.out.print("Ingrese la nota #" + i + ": ");
                double nota = sc.nextDouble();
                sumaNotas += nota;
            }
            
            double promedio = sumaNotas / cantidadNotas;
            
            System.out.println("\n=== RESULTADO ===");
            System.out.println("Promedio: " + promedio);
            
            if(promedio >= 3.0) {
                System.out.println("APROBADO");
            } else {
                System.out.println("REPROBADO");
            }
        }
        
        sc.close();
    }
}
