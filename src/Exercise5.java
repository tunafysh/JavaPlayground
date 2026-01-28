import java.util.Scanner;

public class Exercise5 {
    public static void main(String[] args) {
        Scanner sk = new Scanner(System.in);

        int acc = 0, n;

        System.out.print("Enter n: ");
        n = sk.nextInt();

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                acc += 1;
            }
        }

        System.out.println("The result is: "+acc);
        sk.close();
    }
}