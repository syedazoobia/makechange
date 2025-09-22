package Program;

import java.util.Scanner;
import model.*;

public class Test_Program {

    public void run() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Amount to pay: ");
        int bill = sc.nextInt();

        System.out.print("Amount given: ");
        int paid = sc.nextInt();

        if (paid < bill) {
            System.out.println("Not enough money given. Please try again.");
            sc.close();
            return;  
            
        }

        int change = paid - bill;
        System.out.println("\nChange to return: Rs. " + change + "\n");

        Money m = new Money();
        Change_Finder finder = new Change_Finder(m);
        finder.Print_change(change);

        sc.close();  
    }
}