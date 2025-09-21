
/*
 * 123
 * 
 */
import java.util.Scanner;

public class PerfectNumber {
    public static boolean isPerfect(int data) {
        int result = 0, temp = data;
        while (data != 0) {
            int num = data % 10;
            result = result + factorial(num);
            data = data / 10;
        }
        if (result == temp) {
            return true;
        }
        return false;
    }

    public static int factorial(int num) {
        int res = 1;
        for (int i = num; i >= 1; i--) {
            res = res * i;
        }

        System.out.println(res);
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        boolean ans = isPerfect(x);
        System.out.println(ans);
        if (ans) {
            System.out.println(x + " is a perfect number");
        } else {
            System.out.println(x + " is not a perfect number");
        }
        sc.close();
    }
}
