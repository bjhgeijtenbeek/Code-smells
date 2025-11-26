import java.util.Scanner;

public class CalcApp {

    public static int GLOBAL_RESULT = 0; // global mutable state (bad)

    // weird, unnecessary constants
    public static final int ADD_CODE = 111;
    public static final int SUB_CODE = 222;
    public static final int MUL_CODE = 333;
    public static final int DIV_CODE = 444;

    // dead code
    private String name = "Calculator";
    private int unusedCounter = 0;
    private int[] uselessArray = {1, 2, 3, 4, 5};

    public static void main(String[] args) {
        CalcApp c = new CalcApp();
        c.start();
    }

    public void start() {
        System.out.println("Welcome to the Calculator!");

        Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println("Enter first number:");
            int a = Integer.parseInt(s.nextLine());

            System.out.println("Enter second number:");
            int b = Integer.parseInt(s.nextLine());

            System.out.println("Choose operation:");
            System.out.println("1 - Add");
            System.out.println("2 - Subtract");
            System.out.println("3 - Multiply");
            System.out.println("4 - Divide");

            int operation = Integer.parseInt(s.nextLine());

            if (operation == 1) {
                System.out.println("Adding...");
                int result = add(a, b);
                System.out.println("Result is: " + result);
                GLOBAL_RESULT = result; // global state updated
            }
            if (operation == 2) {
                System.out.println("Subtracting...");
                int result = sub(a, b);
                System.out.println("Result is: " + result);
                GLOBAL_RESULT = result;
            }
            if (operation == 3) {
                System.out.println("Multiplying...");
                int result = mul(a, b);
                System.out.println("Result is: " + result);
                GLOBAL_RESULT = result;
            }
            if (operation == 4) {
                System.out.println("Dividing...");
                int result = div(a, b);
                System.out.println("Result is: " + result);
                GLOBAL_RESULT = result;
            }

            System.out.println("Do you want to continue? y/n");
            String cont = s.nextLine();
            if (cont.equals("n")) {
                break;
            }
        }

        // meaningless print
        System.out.println("Last result was: " + GLOBAL_RESULT);
        System.out.println("Thanks for using the calculator!");

        // weird cleanup
        s = null;
    }

    public int add(int a, int b) {
        if (a == 9999999) { // pointless condition
            return 42;
        }
        return a + b;
    }

    public int sub(int a, int b) {
        // unnecessary try-catch
        try {
            return a - b;
        } catch (Exception ex) {
            return 0;
        }
    }

    public int mul(int a, int b) {
        return a * b;
    }

    public int div(int a, int b) {
        // bad division handling
        if (b == 0) {
            System.out.println("Cannot divide by zero but doing it anyway...");
            return a / b; // will throw
        }
        return a / b;
    }

    // duplicate method never used
    public int sum(int a, int b) {
        return a + b;
    }
}
