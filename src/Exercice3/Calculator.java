package Exercice3;
public class Calculator {
    public void divide(int a, int b) {
        try {
            System.out.println("Result: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero not possible.");
        }
    }

    public void convertToNumber(String text) {
        try {
            int num = Integer.parseInt(text);
            System.out.println("Converted number: " + num);
        } catch (NumberFormatException e) {
            System.out.println("Error: '" + text + "' is not a valid number.");
        }
    }

    public void calculate(String op, int a, int b) {
        switch (op) {
            case "+" -> System.out.println("Result: " + (a + b));
            case "-" -> System.out.println("Result: " + (a - b));
            case "*" -> System.out.println("Result: " + (a * b));
            case "/" -> divide(a, b);
            default -> System.out.println("Error: Operation '" + op + "' not supported");
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("--- Testing Exceptions ---");
        calc.calculate("/", 10, 0);
        calc.convertToNumber("abc");
        calc.calculate("&", 5, 2);
    }
}