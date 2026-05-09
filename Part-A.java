import java.util.Scanner;

public class PartA {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer number: ");
        int userInput = sc.nextInt();
        sc.close();

        if (userInput == 0) {
            System.out.println("Binary of 0 is: 0");
            return;
        }

        int temp = userInput;
        int bitCount = 0;

        while (temp > 0) {
            temp /= 2;
            bitCount++;
        }

        int[] binaryDigits = new int[bitCount];
        temp = userInput;

        for (int i = bitCount - 1; i >= 0; i--) {
            binaryDigits[i] = temp % 2;
            temp /= 2;
        }

        System.out.print("Binary of " + userInput + " is: ");
        for (int digit : binaryDigits) {
            System.out.print(digit);
        }
        System.out.println();
    }
}
