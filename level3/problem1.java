import java.util.Scanner;

public class problem1 {
    static int fibRec(int n) {
        if (n <= 1)
            return n;
        return fibRec(n - 1) + fibRec(n - 2);
    }

    static void fibIter(int n) {
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        fibIter(n);

        for (int i = 0; i < n; i++) {
            System.out.print(fibRec(i) + " ");
        }

        sc.close();
    }
}