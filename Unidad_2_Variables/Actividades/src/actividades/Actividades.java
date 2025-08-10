
package actividades;
import java.util.Scanner;

public class Actividades {
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
       int primer_numero, segundo_numero;
       
        System.out.println("Ingrese el primer numero: ");
        primer_numero = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Ingrese segundo numero: ");
        segundo_numero = sc.nextInt();
        sc.nextLine();
        
        System.out.println("La suma es: " + (primer_numero + segundo_numero));
        System.out.println("La multiplicacion es: " + primer_numero * segundo_numero);
        System.out.println("¿Son iguales los numeros ingresados?: " + (primer_numero == segundo_numero));
        System.out.println("¿Es el primer numero menor que el segundo?: " + (primer_numero < segundo_numero));
        System.out.println("¿Es el segundo numero mayor o igual que el primero?: " + (primer_numero >= segundo_numero));
        
    }
    
}
