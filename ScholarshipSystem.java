import java.util.ArrayList;
import java.util.Arrays;

public class ScholarshipSystem {
    public static void main(String args[]) {
        ArrayList<Integer> marks = new ArrayList<>(Arrays.asList(88, 45, 92, 33, 72, 68, 55, 81, 39, 70, 95, 62));

        int fullsch = 0;
        int halfsch = 0;
        int nosch = 0;
        int sum = 0;
        double avg = 0;
        int belowavg = 0;

        for (int i = 0; i < 12; i++) {
            if (marks.get(i) < 40) {
                marks.set(i, 40); //grace marks policy
            }
        }

        for (int i = 0; i < 12; i++) {
            sum += marks.get(i); // for calculating average
            if (marks.get(i) > 85) { //categorizing students
                fullsch++;
            } else if (marks.get(i) >= 70 && marks.get(i) <= 85) {
                halfsch++;
            } else {
                nosch++;
            }
        }

        avg = sum / 12.0;

        for (int i = 0; i < 12; i++) {
            if (marks.get(i) < avg) {
                belowavg++; //below average student count
            }
        }
        System.out.println("Average marks of class : " + avg);

        System.out.println("Number of students with full scholarship : " + fullsch);
        System.out.println("Number of students with half scholarship : " + halfsch);
        System.out.println("Number of students with no scholarship : " + nosch);

        System.out.println("Number of students who scored below class average : " + belowavg);

        System.out.println("Updated array after granting grace marks: ");
        for (int i = 0; i < 12; i++) {
            System.out.println(marks.get(i));
        }

    }
}