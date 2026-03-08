import java.util.Scanner;
import java.util.ArrayList;

public class HospitalSystem {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        ArrayList<ArrayList<Double>> temps = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            temps.add(new ArrayList<Double>());
            for (int j = 0; j < 7; j++) {
                System.out.println("Enter temperature for #" + (i + 1) + " patient on #"
                        + (j + 1) + " day");

                double inputtemp = sc.nextDouble();

                if (inputtemp < 95) {
                    temps.get(i).add(95.0);
                } else {
                    temps.get(i).add(inputtemp);
                }
            }
        }

        // Using ArrayList for average temperatures
        ArrayList<Double> avgtemp = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            avgtemp.add(0.0);
        }

        double temp; // for calculating sum of each patient's temperature
        int hightemp = 0; // count temperatures > 100

        for (int i = 0; i < 5; i++) {
            temp = 0.0;
            for (int j = 0; j < 7; j++) {
                // Accessing 2D data: get patient i, then get day j
                double currentTemp = temps.get(i).get(j);
                temp += currentTemp;
                if (currentTemp > 100) {
                    hightemp++;
                }
            }
            avgtemp.set(i, temp / 7.0);
        }

        double max = 0;
        int patient = 0;

        for (int i = 0; i < 5; i++) {
            if (avgtemp.get(i) > max) {
                max = avgtemp.get(i);
                patient = i + 1;
            }
        }

        System.out.println("Average temperature of patients : ");
        for (int i = 0; i < 5; i++) {
            System.out.println("#" + (i + 1) + " patient's temperature : " + avgtemp.get(i));
        }

        System.out.println("Highest overall weekly average temperature : " + patient);

        System.out.println("Temperatures exceeded 100 F " + hightemp + " times.");

        sc.close();
    }
}