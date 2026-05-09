import java.util.Scanner;

public class PartB {

    // User defined function:
    // Takes an integer as parameter, calculates its binary
    // representation, stores it in an integer array and returns it
    static int[] getBinaryDigits(int value) {

        if (value == 0) {
            return new int[]{0};
        }

        int temp = value;
        int bitCount = 0;

        // First pass: count how many bits are needed
        while (temp > 0) {
            temp /= 2;
            bitCount++;
        }

        // Create array sized exactly to the number of bits
        int[] binaryDigits = new int[bitCount];
        temp = value;

        // Second pass: fill array with binary digits
        for (int i = bitCount - 1; i >= 0; i--) {
            binaryDigits[i] = temp % 2;
            temp /= 2;
        }

        return binaryDigits;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer number: ");
        int userInput = sc.nextInt();
        sc.close();

        // Call user defined function and store returned array
        int[] binaryArray = getBinaryDigits(userInput);

        System.out.print("Binary of " + userInput + " is: ");
        for (int digit : binaryArray) {
            System.out.print(digit);
        }
        System.out.println();
    }
}
