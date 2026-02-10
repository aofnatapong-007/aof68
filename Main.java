import com.npru.se.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        IO.print("Input yourname : ");
        String name = input.nextLine();
        IO.println("Your name is " + name);

        IO.print("Input your age : ");
        byte age = input.nextByte();
        IO.print("Your name is " + name + " and Age is " + age);
        if (age >= 18) {
            IO.println(name.toUpperCase() + " You can Vote");
        } else {
            IO.println(name.toUpperCase() + " You can not Vote");
        }
        // int amoutofstudent = 10;
        // double price = 25.50;
        // String productname = "Mocha Coffee";

        // System.out.printf("Number of Student : %d %n", amoutofstudent);
        // System.out.printf("Price is : %.2f \n", price);
        // System.out.printf("%s : %.2f \n", productname, price);
        // System.out.printf("%s : %.2f \n", "Late Coffee", 45.25);
        // System.out.println("Hello Main");
        // SubMain sub = new SubMain();
        // SubMain.HelloSubMain();
    }
}
