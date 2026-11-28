package recover.MCD;
import java.util.Scanner;

public class numbers {
    protected int number1;
    protected int number2;

    public numbers(int number1, int number2) {
        this.number1 = number1;
        this.number2 = number2;
    }

    public Integer MCD(Integer number1, Integer number2) {
        if (number1 == number2) {
            return number1;
        }

        if (number1 >= number2) {
            return MCD(number1 - number2, number2);
        }

        if (number2 > number1) {
            return MCD(number1, number2 - number1);
        }

        if (number1 == 0) {
            return number2;
        }

        if (number2 == 0) {
            return number1;
        }
        return MCD(number1, number2);
    }

}