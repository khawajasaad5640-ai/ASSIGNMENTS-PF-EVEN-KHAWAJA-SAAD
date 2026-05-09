import java.util.Scanner;

public class PartC {

    static String convertToBinaryString(int number) {
        int num = number;
        String binStr = "";

        if (num == 0) {
            return "0";
        }

        while (num > 0) {
            binStr = (num % 2) + binStr;
            num = num / 2;
        }

        return binStr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        String output = convertToBinaryString(num);
        System.out.println("Binary representation of " + num + " is: " + output);
        sc.close();
    }
}
