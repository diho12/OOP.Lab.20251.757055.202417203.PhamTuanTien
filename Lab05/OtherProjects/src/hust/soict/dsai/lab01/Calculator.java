package hust.soict.dsai.lab01;

import javax.swing.JOptionPane;

public class Calculator {

    public static double sum(double a, double b) {
        return a + b;
    }

    public static double dif(double a, double b) {
        return a - b;
    }

    public static double dup(double a, double b) {
        return a * b;
    }

    public static double quotient(double a, double b) {
        if (b == 0) {
            JOptionPane.showMessageDialog(null, "Error: Cannot divide by zero.", "Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1); // Exit with an error code
        }
        return a / b;
    }

    public static void main(String[] args) {
        String inputA, inputB;
        double a, b;

        inputA = JOptionPane.showInputDialog("Nhap a");
        inputB = JOptionPane.showInputDialog("Nhap b");
        a = Double.parseDouble(inputA);
        b = Double.parseDouble(inputB);

        double result = 0;
        String choice;

        switch (choice=JOptionPane.showInputDialog("Choose an operation:\n1. Sum\n2. Difference\n3. Duplicate \n4. Quotient\nPress any key to exit...")) {
            case "1":
                result = sum(a, b);
                break;
            case "2":
                result = dif(a, b);
                break;
            case "3":
                result = dup(a, b);
                break;
            case "4":
                result = quotient(a, b);
                break;
            default:
                JOptionPane.showMessageDialog(null, "Invalid choice. Exiting.");
                System.exit(1); // Exit the program
                break;
        }

        // Display the final result
        JOptionPane.showMessageDialog(null, "The result is: " + result);
        System.exit(0);
    }
}