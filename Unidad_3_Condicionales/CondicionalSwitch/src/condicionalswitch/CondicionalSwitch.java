package condicionalswitch;

public class CondicionalSwitch {
   
    public static void main(String[] args) {
      
        /*char vocal = "U";
        
        switch(vocal){
            case "A":
                System.out.println("Vocal A");
                break;
            case "B":
                System.out.println("Vocal B");
                break;
             case "C":
                System.out.println("Vocal C");
                break;
             case "U":
                System.out.println("Vocal U");
                break;    
             default:
                 System.out.println("Letra no registrada");
        }*/
        
        int mes = 0;
        String nom_mes= "";
        
        switch(mes){
            case 1 ->
                nom_mes = "Enero";
            case 2 ->
                nom_mes = "Febrero";
            case 3 ->
                nom_mes = "Marzo";
            case 4 ->
                nom_mes = "Abril";
            case 5 ->
                nom_mes = "Mayo";
                     
        }
        System.out.println("Mes: " + nom_mes);
    }
    
}
