public class Calculator {
//A basic calculator to show how to make/use methods

    public Calculator(){
        //Default constructor
    }

    public int add(int a, int b){
        return a + b;
    }

    public int subtract(int a, int b){
        return a - b;
    }

    public int multiply(int a, int b){
        return a * b;
    }

    public double divide(int a, int b) {
        return a / b;
    }

    public int mod(int a, int b) {
        return a % b;
    }

    public static void main(String[] args){
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(5, 6));
        System.out.println(calculator.subtract(10, 3));
        System.out.println(calculator.multiply(4, 6));
        System.out.println(calculator.divide(95, 3));
        System.out.println(calculator.mod(10, 3));
    }
}