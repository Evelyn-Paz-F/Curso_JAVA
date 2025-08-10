package arreglosunidimensionales;

public class ArreglosUnidimensionales {

    public static void main(String[] args) {
        //Declarar e inicializar array
        int numero[]= new int[5];
        
        numero[0] = 4;
        numero[1] = 5;
        numero[2] = 6;
        numero[3] = 7;
        numero[4] = 8;
        
        System.out.println("El numero es: "  + numero[3]);
        
        int notas [] = {4,5,6,7,8};
        
        //Recorrer arreglo
        for(int i = 0; i < notas.length; i++ ){
            System.out.println("La nota es: " + notas[i]);
        }
    }
    
}
