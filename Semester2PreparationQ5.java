class Calculator {

    // Add two integers
    int add(int a, int b) {
        return a + b;
    }

    // Multiply two integers
    int multiply(int a, int b) {
        return a * b;
    }

    // Square an integer
    int square(int a) {
        return a * a;
    }
}

public class Semester2PreparationQ5 {
	public static void main (String []args){
		
	 Calculator calc = new Calculator();

        // First expression: (3*4 + 5*7)^2
        int firstPart = calc.multiply(3, 4);   // 3*4
        int secondPart = calc.multiply(5, 7);  // 5*7
        int sum1 = calc.add(firstPart, secondPart);  // 3*4 + 5*7
        int result1 = calc.square(sum1);       // square of sum
        System.out.println("Result of (3*4 + 5*7)^2 = " + result1);

        // Second expression: (4+7)^2 + (8+3)^2
        int sum2 = calc.add(4, 7);             // 4+7
        int sum3 = calc.add(8, 3);             // 8+3
        int squareSum2 = calc.square(sum2);    // (4+7)^2
        int squareSum3 = calc.square(sum3);    // (8+3)^2
        int result2 = calc.add(squareSum2, squareSum3);  // sum of squares
        System.out.println("Result of (4+7)^2 + (8+3)^2 = " + result2);			
		
		
	}
}
