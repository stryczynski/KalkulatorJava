import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Podaj pierwszą liczbę: ");
        double num1 = scanner.nextDouble();
        System.out.println("Podaj drugą liczbę: ");
        double num2 = scanner.nextDouble();
        System.out.println("Podaj działanie (+, -, *, /): ");
        String operation = scanner.next();
        double result;

        switch(operation){
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                result = num1 / num2;
                break;
            default:
                System.out.println("Nieznane działanie");
                return;
        }

        System.out.println("Wynik: " + result);
        scanner.close();
    }
}