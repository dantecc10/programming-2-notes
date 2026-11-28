package recover.Calculadora;

public class CheckValidOperation extends Exception{
    public CheckValidOperation(char message){
        System.out.println("La entrada ingresada es inválida, por favor, ingrese un operador (+, -, *, /)");
    }
}