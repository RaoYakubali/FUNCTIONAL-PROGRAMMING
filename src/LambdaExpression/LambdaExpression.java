package LambdaExpression;

public class LambdaExpression {

}
@FunctionalInterface
interface MyInterface {
    int add(int a, int b);
    
    public static void main(String[] args) {
        // Lambda Expression for addition
        MyInterface sum = (a, b) -> a + b;

        System.out.println("Sum is: " + sum.add(10, 20));
    }
}

