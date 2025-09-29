public class Main {
    public static void main(String[] args) {
        Integer num1 = 10;  // int -> Integer
        Integer num2 = 20;  // int -> Integer
        Integer num3 = 30;  // int -> Integer

        // Unboxing: converting Integer to int automatically during operations
        int sum = num1 + num2 + num3;  

        // Printing the result
        System.out.println("Sum of Integers using Autoboxing and Unboxing: " + sum);
    }
}