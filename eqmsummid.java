import java.util.*;

public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        int total = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            total += a[i];
        }

        int right = total;
        int left = 0;

        for (int i = 0; i < n; i++) {
            right -= a[i];

            if (left == right) {
                System.out.println(i);
                System.out.println(right);
                return;
            }

            left += a[i];
        }

        System.out.println(-1);
    }
}
