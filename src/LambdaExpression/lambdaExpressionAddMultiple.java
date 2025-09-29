package LambdaExpression;

public class lambdaExpressionAddMultiple {
    @FunctionalInterface
    interface Calculator {
        int operation(int a, int b);

        public static void main(String[] args) {
            // Lambda with multiple parameters
            Calculator add = (a, b) -> a + b;
            Calculator multiply = (a, b) -> a * b;

            System.out.println("Addition: " + add.operation(10, 20));
            System.out.println("Multiplication: " + multiply.operation(5, 6));
        }
    }

}
