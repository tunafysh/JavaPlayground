import java.util.Scanner;

public class Exercise9 {
    public static void main(String[] args) {
        Scanner sk = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sk.nextInt();

        char[] strN = Integer.toString(n).toCharArray();

        int[] digits = new int[strN.length];

        for (int i = 0; i < strN.length; i++){
            digits[i] = strN[i] - '0';
        }

        int[] revDigits = digits.clone();

        int k = digits.length;

        for (int i = 0; i < k - 1; i++) {
            for (int j = 0; j < k - i - 1;  j++) {
                if (digits[j] > digits[j + 1]) {
                    int temp = digits[j];
                    digits[j] = digits[j + 1];
                    digits[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < k -1; i++) {
            for( int j = 0; j< k - i - 1; j++) {
                if (revDigits[j] < revDigits[j + 1]) {
                    int temp = revDigits[j];
                    revDigits[j] = revDigits[j + 1];
                    revDigits[j + 1] = temp;
                }
            }
        }

        System.out.print("The digits are: ");
        for (int d : digits) System.out.print(d + " ");
        System.out.println();
        System.out.print("The reverse digits are: ");
        for (int d : revDigits) System.out.print(d + " ");


        sk.close();
    }
}