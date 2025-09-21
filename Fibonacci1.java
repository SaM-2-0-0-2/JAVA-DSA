public class Fibonacci1 {
    public static void main(String[] args) {
        int n = 10; // Number of terms
        System.out.print("Fibonacci Series: ");
        for (int i = 0; i < n; i++) {
            System.out.print(f(i));
            if (i < n - 1) {
                System.out.print(", ");
            }
        }
    }

    public static int f(int n) {
        if (n <= 1)
            return n;
        return f(n - 1) + f(n - 2);
    }
}