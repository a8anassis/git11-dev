package gr.aueb.cf;

/**
 * Add method.
 */
public class Main {

    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int sum = 0;
        int divResult = 0;

        sum = add(a, b);
        divResult = div(a, b);

        System.out.println("Το αποτέλεσμα είναι: " + sum);
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int sub(int a, int b) {
        return a - b;
    }

    public static int div(int a, int b) {
        if (b == 0) return 0;
        return a / b;
    }
}
