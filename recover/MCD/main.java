package recover.MCD;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el primer número: ");
        int number1 = scanner.nextInt();
        System.out.println("Ingresa el segundo número: ");
        int number2 = scanner.nextInt();
        numbers numbers = new numbers(number1, number2);
        System.out.println("El máximo común divisor entre " + number1 + " y " + number2 + " es " + numbers.MCD(number1, number2));
    }
}