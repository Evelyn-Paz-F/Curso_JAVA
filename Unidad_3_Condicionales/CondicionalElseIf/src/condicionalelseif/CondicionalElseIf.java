package condicionalelseif;

public class CondicionalElseIf {

    public static void main(String[] args) {
        int hora = 5;

        //1 hora a 11 horas
        if (hora >= 1 && hora < 12) {
            System.out.println("Buenos dias");
            //12 horas a 17 horas
        } else if (hora >= 11 && hora < 18) {
            System.out.println("Buenas tardes");
            //18 horas a 24 horas
        } else if (hora >= 18 && hora < 24) {
            System.out.println("Buenas noches");

        }else{
            System.out.println("Hora inválida");
        }

    }

}
