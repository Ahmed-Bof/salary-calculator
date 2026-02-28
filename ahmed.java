import java.util.Scanner;

public class ahmed {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number:");
        int no = scanner.nextInt();
        int sumodd = 0;
        int sumeven = 0;
        for (int i = 1; i <= no; i++) {
            if (i % 2 != 0) {
                sumodd += i;
            } else {
                sumeven += i;
            }
        }
        System.out.println("Sum of odd numbers from 1 to " + no + " is: " + sumodd);
        System.out.println("Sum of even numbers from 1 to " + no + " is: " + sumeven);
        scanner.close();
    }

}
