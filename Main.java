import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        //Declaration
        double celsius, fahrenheit;
        int choice;

        System.out.println("Temperature Converter\n1.Celsius to Fahrenheit\n2.Fahrenheit to Celsius");
        System.out.print("Your Choice : ");

        if (scanner.hasNextInt()) {
            choice = scanner.nextInt();
            if (choice == 1) {
                System.out.print("Celsius to Fahrenheit : ");
                celsius = scanner.nextDouble();
                double result = (celsius * 9 / 5) + 32;
                System.out.printf("%.2f°F", result);
            } else if (choice == 2) {
                System.out.print("Fahrenheit to Celsius : ");
                fahrenheit = scanner.nextDouble();
                double result = (fahrenheit - 32) * 5 / 9;
                System.out.printf("%.2f°C", result);

            } else {
                System.out.println("Invalid choice");
            }
        }
        else {
            System.out.println("Only select between 1 or 2 option");
        }

        scanner.close();
    }
}