package functional_Inteface_andLambda;

public class Main1 {
    static void main(String[] args) {
        MathOperations add = (x, y) -> x + y;
        MathOperations subtract = (x, y) -> x - y;
        MathOperations multiply = (x, y) -> x * y;
        MathOperations divide = (x, y) -> x / y;

        System.out.println(add.operate(45.1,45));
        System.out.println(subtract.operate(12,10));
        System.out.println(multiply.operate(10.1, 10));
        System.out.println(divide.operate(9.5, 3));

    }
}
