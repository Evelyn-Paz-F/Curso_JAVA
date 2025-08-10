package municipalidad;
import java.util.Scanner;

public class Municipalidad {

      
        Scanner sc= new Scanner(System.in);
        
       
    String plate;
    String type;
    String brand;
    int year;
    String ownerRut;
    String ownerName;
    String address;
    String insuranceStatus;
    int municipalCode;
}

class CirculationPermit {
    int permitsSold;
    double totalAmount;
    double[] municipalSubvention;

    public CirculationPermit() {
        municipalSubvention = new double[5];
        permitsSold = 0;
        totalAmount = 0.0;
    }

    public void addSale(String plate, int municipalCode, double amount) {
        permitsSold++;
        totalAmount += amount;
        this.municipalSubvention[municipalCode - 1] += amount * 0.1;
    }

    public void printReport() {
        System.out.println("Total permits sold: " + permitsSold);
        System.out.println("Total amount: " + totalAmount);
        System.out.println("Subvention per municipal code:");
        for (int i = 0; i < municipalSubvention.length; i++) {
            System.out.println("C-" + (i + 1) + ": " + municipalSubvention[i]);
        }
    }
}

public class Main {
    static void printMunicipalities() {
        System.out.println("Select a municipal code:");
        System.out.println("C-001 Viña");
        System.out.println("C-002 Quilpué");
        System.out.println("C-003 Concón");
        System.out.println("C-004 Quillota");
        System.out.println("C-005 Valparaíso");
    }

    static int getMunicipalCodeInput() {
        Scanner scanner = new Scanner(System.in);
        int code;
        do {
            System.out.print("Enter the code: ");
            code = scanner.nextInt();
        } while (code < 1 || code > 5);
        return code;
    }

    static Vehicle getVehicleInfo(String plate, String[] infoA, String[][] duenoV) {
        for (int i = 0; i < infoA.length; i++) {
            if (plate.equals(infoA[i].substring(0, 7))) {
                String[] data = infoA[i].split("%");
                String[] ownerData = duenoV[Integer.parseInt(data[1].substring(1)) - 1].split("\\$");
                return new Vehicle(plate, data[0], data[1], Integer.parseInt(data[2]), ownerData[0], ownerData[1], ownerData[2], duenoV[Integer.parseInt(data[1].substring(1)) - 1].split("\\$")[3], getMunicipalCodeInput());
            }
        }
        return null;
    }

    static double calculateAmount(Vehicle vehicle) {
        int year = Integer.parseInt(vehicle.plate.substring(7, 9));
        switch (vehicle.type) {
            case "auto":
            case "jeep":
                if (year >= 2000 && year <= 2015) {
                    return 30000;
                } else if (year >= 2016 && year <= 2023) {
                    return 40000;
                }
                break;
            case "moto":
                if (year >= 2000 && year <= 2015) {
                    return 20000;
                } else if (year >= 2016 && year <= 2023) {
                    return 25000;
                }
                break;
            case "camion":
            case "camioneta":
                if (year >= 2000 && year <= 2015) {
                    return 40000;
                } else
    

