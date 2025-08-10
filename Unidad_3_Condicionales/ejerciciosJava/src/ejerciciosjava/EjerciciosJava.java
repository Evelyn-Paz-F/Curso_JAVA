
package ejerciciosjava;
import java.util.Scanner;

public class EjerciciosJava {

    public static void main(String[] args) {
        // Ingresar dos números y determinar cuál es el mayor o si son iguales.
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese un numero");
        int num1= sc.nextInt();
        sc.nextLine();
        
        System.out.println("Ingrese un numero");
        int num2= sc.nextInt();
        sc.nextLine();
        
        if(num1 > num2){
            System.out.println(num1 + " es mayor");
        }else if(num2 > num1){
            System.out.println(num2 + " es mayor");
        }else{
            System.out.println("Ambos numeros son iguales");
        }
    }
    
}
