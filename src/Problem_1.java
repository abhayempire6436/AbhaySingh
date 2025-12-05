import java.util.Scanner;

public class Problem_1 {
    static void main(String args[]){
        Scanner scan = new Scanner(System.in);
//        System.out.println("Enter Two Numbers");
        double a, b;

        System.out.print("Enter first number: ");
        // Taking input of first number
        a = scan.nextDouble();

        System.out.print("Enter second number: ");
        // Taking input of second number
        b = scan.nextDouble();

        // Creating object of Calculator class
        Calculator obj = new Calculator(a, b);
        System.out.println("Press Respected keys for operation");
        System.out.println("Press 1 For +");
        System.out.println("Press 2 For -");
        System.out.println("Press 3 For x");
        System.out.println("Press 4 For /");
        String opr = scan.next();

        // Using Switch case for calculation
        switch(opr){
            case "+":
                obj.sum();
                break;
            case "-":
                obj.subtract();
                break;
            case "x":
                obj.multiplication();
                break;
            case "/":
                obj.division();
                break;
        }
    }
}

// Declaring and Initializing class Calculator
class Calculator{
    static double num1, num2;

    Calculator(double a, double b){
        num1 = a;
        num2 = b;
    }

    public static void sum(){
        System.out.println(num1+num2);
    }

    public static void subtract(){
        System.out.println(num1-num2);
    }

    public static void multiplication(){
        System.out.println(num1*num2);
    }

    public static void division(){
        System.out.println(num1/num2);
    }
}
