import java.util.Scanner;

class NumberConverter {

    // Convert any number from given base to decimal
    public static int toDecimal(String number, int base) {
        if (base == 1) return number.length(); // unary
        return Integer.parseInt(number, base);
    }

    // Convert decimal to given base
    public static String fromDecimal(int decimal, int base) {
        if (base == 1) return "1".repeat(decimal);
        switch (base) {
            case 2: return Integer.toBinaryString(decimal);
            case 8: return Integer.toOctalString(decimal);
            case 10: return Integer.toString(decimal);
            case 16: return Integer.toHexString(decimal).toUpperCase();
            default: return "Invalid base!";
        }
    }
}

class ArithmeticMachine {

    public static int add(int a, int b) { return a + b; }
    public static int subtract(int a, int b) { return a - b; }
    public static int multiply(int a, int b) { return a * b; }
    public static int divide(int a, int b) { return b != 0 ? a / b : 0; }
    public static int increment(int a) { return a + 1; }
    public static int decrement(int a) { return a - 1; }
    public static int modulus(int a, int b) { return a % b; }
    public static int power(int a, int b) { return (int) Math.pow(a, b); }
}

public class TuringMachineSimulator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        System.out.println("=== Turing Machine Arithmetic & Conversion Simulator ===");
        System.out.println("Supported bases: 1=Unary, 2=Binary, 8=Octal, 10=Decimal, 16=Hexadecimal");

        System.out.print("Enter input base: ");
        int inputBase = sc.nextInt();

        System.out.print("Enter output base: ");
        int outputBase = sc.nextInt();

        System.out.print("Enter first number: ");
        String num1 = sc.next();
        int a = NumberConverter.toDecimal(num1, inputBase);
        int b = 0, result = 0;

        // Display menu for operation selection
        System.out.println("\nChoose the operation to perform:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Increment");
        System.out.println("6. Decrement");
        System.out.println("7. Modulus");
        System.out.println("8. Power");
        System.out.print("Enter your choice (1–8): ");
        choice = sc.nextInt();

        // Take second number if operation needs it
        if (choice >= 1 && choice <= 4 || choice == 7 || choice == 8) {
            System.out.print("Enter second number: ");
            String num2 = sc.next();
            b = NumberConverter.toDecimal(num2, inputBase);
        }

        switch (choice) {
            case 1:
                result = ArithmeticMachine.add(a, b);
                System.out.println("Operation: Addition");
                break;
            case 2:
                result = ArithmeticMachine.subtract(a, b);
                System.out.println("Operation: Subtraction");
                break;
            case 3:
                result = ArithmeticMachine.multiply(a, b);
                System.out.println("Operation: Multiplication");
                break;
            case 4:
                result = ArithmeticMachine.divide(a, b);
                System.out.println("Operation: Division");
                break;
            case 5:
                result = ArithmeticMachine.increment(a);
                System.out.println("Operation: Increment");
                break;
            case 6:
                result = ArithmeticMachine.decrement(a);
                System.out.println("Operation: Decrement");
                break;
            case 7:
                result = ArithmeticMachine.modulus(a, b);
                System.out.println("Operation: Modulus");
                break;
            case 8:
                result = ArithmeticMachine.power(a, b);
                System.out.println("Operation: Power");
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        String output = NumberConverter.fromDecimal(result, outputBase);
        System.out.println("\nResult in base " + outputBase + " : " + output);
        System.out.println("===========================================================");
    }
}
