import java.util.function.*;

public class Calculator {
    static Supplier<Calculator> instance = Calculator::new;

    BinaryOperator<Integer> plus = (x, y) -> x + y;
    BinaryOperator<Integer> minus = (x, y) -> x - y;
    BinaryOperator<Integer> multiply = (x, y) -> x * y;
    BinaryOperator<Integer> devide   = (x, y) -> y != 0 ? x / y : 0; //в условии пропишем безопасный делитель через лямбду
    //BinaryOperator<Integer> devide = (x, y) -> x / y;
    // Условие не пригодно, т.к. может возникнуть '0'(как у нас в примере),
    // а на ноль делить нельзя и в консоль выведится ошибка ArithmeticException: / by zero.

    UnaryOperator<Integer> pow = x -> x * x;
    UnaryOperator<Integer> abs = x -> x > 0 ? x : x * -x;
    //UnaryOperator<Integer> abs = x -> x > 0 ? x : x * -1;

    Predicate<Integer> isPositive = x -> x > 0;

    Consumer<Integer> println = System.out::println;
}
