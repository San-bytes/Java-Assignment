import java.util.Scanner;

public class Car {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Car Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.println("Car Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
    }
}