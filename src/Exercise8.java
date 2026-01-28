import java.util.Scanner;

public class Exercise8 {
    public static void main(String[] args) {
        Scanner sk = new Scanner(System.in);

        int acc = 1, n;

        System.out.print("Enter n: ");
        n = sk.nextInt();

        for(int i = 1; i <= n; i++){
            acc *= (i+1);
        }

        System.out.println("The result is: "+acc);
        sk.close();
    }
}