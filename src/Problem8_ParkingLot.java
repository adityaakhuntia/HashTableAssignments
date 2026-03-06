import java.util.*;

public class Problem8_ParkingLot {

    static String[] parking = new String[10];

    public static void main(String[] args){

        parkVehicle("ABC123");
        parkVehicle("XYZ999");

        exitVehicle("ABC123");
    }

    static void parkVehicle(String plate){

        int hash = Math.abs(plate.hashCode()) % parking.length;

        while(parking[hash]!=null){
            hash=(hash+1)%parking.length;
        }

        parking[hash]=plate;

        System.out.println("Parked at spot "+hash);
    }

    static void exitVehicle(String plate){

        for(int i=0;i<parking.length;i++){
            if(plate.equals(parking[i])){
                parking[i]=null;
                System.out.println("Vehicle exited spot "+i);
            }
        }
    }
}