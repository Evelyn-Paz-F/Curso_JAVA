package actividadcondicionales;
import java.util.Scanner;

public class ActividadCondicionales {

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      
      String nombre;
      float valor_compra, descuento = 0, precio_final=0;
      
       System.out.println("Ingrese nombre cliente: ");
       nombre = sc.nextLine();
       System.out.println("Ingrese el valor de la compra: ");
       valor_compra = sc.nextFloat();
       
       /*Instrucciones*/
       
       if(valor_compra < 80){
           descuento = 0;
       }else if(valor_compra >= 80 && valor_compra <= 170){
           descuento = (float) 0.1;
       }else if(valor_compra >= 170 && valor_compra <= 350){
           descuento= (float)0.15;
       }else if(valor_compra > 350 && valor_compra < 600){
           descuento= (float)0.2;
       }
       //Precio final
        precio_final = valor_compra - (valor_compra*descuento);
        
        System.out.println(
                "Nombre del cliente: " + nombre + "\n" +
                "Valor de la compra: " + valor_compra + "\n" +
                "Valor compra con descuento: " + precio_final);
        
   }
   /*
   Ingrese nombre cliente: 
Lorena Martinez
Ingrese el valor de la compra: 
500
Nombre del cliente: Lorena Martinez
Valor de la compra: 500.0
Valor compra con descuento: 400.0
   
Ingrese nombre cliente: 
Angel Gonzalez
Ingrese el valor de la compra: 
75
Nombre del cliente: Angel Gonzalez
Valor de la compra: 75.0
Valor compra con descuento: 75.0   
   
Ingrese nombre cliente: 
Sandra Ramirez
Ingrese el valor de la compra: 
256
Nombre del cliente: Sandra Ramirez
Valor de la compra: 256.0
Valor compra con descuento: 217.6   
   
Ingrese nombre cliente: 
Kelly Villa
Ingrese el valor de la compra: 
304
Nombre del cliente: Kelly Villa
Valor de la compra: 304.0
Valor compra con descuento: 258.4   
   */
}

