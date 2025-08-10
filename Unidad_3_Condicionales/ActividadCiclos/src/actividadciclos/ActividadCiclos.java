
package actividadciclos;

import java.util.Scanner;

/*
 Descripción del problema
 
Imagina que culminaste el segundo semestre de la universidad, en el cual
obtuviste las siguientes notas: Álgebra: 4.5, Cálculo: 4.2, Programación I: 5.0,
Redes: 3.5, Sistemas Operativos: 3.45.
Teniendo en cuenta lo anterior, escribe un programa que solicite tu nombre 
completo y la calificación obtenida en cada asignatura. 
Y como resultado devuelve tu nombre y el promedio del semestre.
 */

public class ActividadCiclos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //Declara variables
        String nombre = "";
        float nota= 0.0f, promedio= 0.0f, sumatoria = 0.0f;
      
        //Solicitar nombre
        System.out.println("Ingrese nombre. ");
        nombre= sc.nextLine();
        
        for(int i= 1; i <= 5; i++){
        //Solicitar calificaciones
        System.out.println("Calificacion obtenida en la materia: " + i);
        nota = sc.nextFloat();
        
        //Sumar las notas ingresadas
        sumatoria = sumatoria + nota;
    }
    }
    
}
