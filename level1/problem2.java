import java.util.Scanner;

public class problem2 {
    static String checkEvenOdd(int n) {
        if (n % 2 == 0)
            return "Even";
        else
            return "Odd";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println(checkEvenOdd(a));
        System.out.println(checkEvenOdd(b));
        sc.close();
    }
}