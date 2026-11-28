package recover.Calculadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double operando1 = 0;
        double operando2 = 0;
        char operador = 'a';
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el primer número: ");
        operando1 = scanner.nextDouble();
        System.out.println("Ingresa el segundo número: ");
        operando2 = scanner.nextDouble();
        System.out.println("Indica la operación (+, -, *, /): ");
        operador = scanner.next().charAt(0);
        try {
            if (operador != '+' && operador != '-' && operador != '*' && operador != '/') {
                throw new CheckValidOperation(operador);
            } else {
                switch (operador) {
                    case '+':
                        System.out.println("El resultado de la suma de " + operando1 + " y " + operando2 + " es: "
                                + (operando1 + operando2));
                        break;
                    case '-':
                        System.out.println("El resultado de la resta de " + operando1 + " y " + operando2 + " es: "
                                + (operando1 - operando2));
                        break;
                    case '*':
                        System.out.println("El resultado de la multiplicación de " + operando1 + " y " + operando2
                                + " es: " + (operando1 * operando2));
                        break;
                    case '/':
                        if (operando2 == 0) {
                            System.out.println("No se puede dividir entre 0");
                            break;
                        }
                        System.out.println("El resultado de la división de " + operando1 + " y " + operando2 + " es: "
                                + (operando1 / operando2));
                        break;
                }
            }
        } catch (CheckValidOperation e) {
            System.out.println(e.getMessage());
        }
    }
}