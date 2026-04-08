import java.util.Scanner;

public class problem3 {
    static double powerUsingMath(double a, double b) {
        return Math.pow(a, b);
    }

    static double powerUsingLoop(int a, int b) {
        double result = 1;
        for (int i = 0; i < b; i++) {
            result *= a;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println(powerUsingMath(a, b));
        System.out.println(powerUsingLoop(a, b));
        sc.close();
    }
}