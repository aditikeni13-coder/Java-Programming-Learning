import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first integer:");
        int a = sc.nextInt();

        System.out.println("Enter second integer:");
        int b = sc.nextInt();

        System.out.println("Largest number: " + Math.max(a, b));
        System.out.println("Smallest number: " + Math.min(a, b));
        System.out.println("Square root: " + Math.sqrt(a));
        System.out.println("Power: " + Math.pow(a, 2));
        System.out.println("Absolute value: " + Math.abs(b));

        sc.close();
    }
}
