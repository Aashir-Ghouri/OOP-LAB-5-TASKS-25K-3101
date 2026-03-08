import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class OrderManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> orders = new ArrayList<>();

        System.out.println("How many orders to add? ");
        int num = sc.nextInt();
        for (int i = 0; i < num; i++) {
            System.out.print("Order " + (i + 1) + " price: ");
            orders.add(sc.nextDouble());
        }

        Iterator<Double> it = orders.iterator();
        while(it.hasNext()) {
            if (it.next() < 500) {
                it.remove();
            }
        }
        for (int i = 0; i < orders.size(); i++) {
            double price = orders.get(i);
            if (price > 5000) {
                orders.set(i, price * 0.90);
            }
        }
        Collections.sort(orders);

        double totalRevenue = 0;

        for (int i = 0; i < orders.size(); i++) {
            totalRevenue += orders.get(i);
        }
        System.out.println("Sorted Orders: " + orders);
        System.out.println("Total Revenue: " + totalRevenue);

        sc.close();
    }
}