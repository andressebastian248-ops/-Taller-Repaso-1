package code;
import java.util.Scanner;

public class CajeroAutomatico {
    public static void main(String[] args) {
        double s=500000;
        Scanner sc=new Scanner(System.in);
        int o;
        do{
            System.out.println("\n1.Consultar\n2.Retirar\n3.Depositar\n4.Salir");
            o=sc.nextInt();
            if(o==1) System.out.println("Saldo: $"+s);
            else if(o==2){
                System.out.print("Retirar: $");
                double r=sc.nextDouble();
                if(r>0&&r<=s){s-=r; System.out.println("Nuevo saldo: $"+s);}
                else System.out.println(r<=0?"Error":"Saldo insuficiente");
            }else if(o==3){
                System.out.print("Depositar: $");
                double d=sc.nextDouble();
                if(d>0){s+=d; System.out.println("Nuevo saldo: $"+s);}
                else System.out.println("Error");
            }else if(o!=4) System.out.println("Opción inválida");
        }while(o!=4);
        sc.close();
    }
}