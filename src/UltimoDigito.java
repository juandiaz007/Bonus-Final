import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int casos = sc.nextInt();
        for (int i = 1; i <= casos; i++) {

            int num = sc.nextInt();

            int factorial = 1;
            for (int j = 1; j <= num; j++) {
                factorial *= j;
            }
                int factorial1 = factorial%10;
                System.out.println(factorial1);
        }
    }
}
