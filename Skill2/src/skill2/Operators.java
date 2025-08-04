package skill2;
import java.util.*;
public class Operators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter first number: ");
	        int a = scanner.nextInt();

	        System.out.print("Enter second number: ");
	        int b = scanner.nextInt();

	        System.out.println("Arithmetic Operators:");
	        System.out.println("Addition: " + (a + b));
	        System.out.println("Subtraction: " + (a - b));
	        System.out.println("Multiplication: " + (a * b));
	        System.out.println("Division: " + (a / b));
	        System.out.println("Modulus: " + (a % b));

	        System.out.println("\nRelational Operators:");
	        System.out.println("a == b: " + (a == b));
	        System.out.println("a != b: " + (a != b));
	        System.out.println("a > b: " + (a > b));
	        System.out.println("a < b: " + (a < b));
	        System.out.println("a >= b: " + (a >= b));
	        System.out.println("a <= b: " + (a <= b));

	        System.out.println("\nLogical Operators:");
	        System.out.println("(a > 0 && b > 0): " + (a > 0 && b > 0));
	        System.out.println("(a > 0 || b > 0): " + (a > 0 || b > 0));
	        System.out.println("!(a > 0): " + !(a > 0));

	        System.out.println("\nBitwise Operators:");
	        System.out.println("a & b: " + (a & b));
	        System.out.println("a | b: " + (a | b));
	        System.out.println("a ^ b: " + (a ^ b));
	        System.out.println("~a: " + (~a));

	        System.out.println("\nAssignment Operators:");
	        int c = a;
	        c += b;
	        System.out.println("c += b: " + c);
	        c -= b;
	        System.out.println("c -= b: " + c);
	        c *= b;
	        System.out.println("c *= b: " + c);
	        c /= b;
	        System.out.println("c /= b: " + c);

	        System.out.println("\nUnary Operators:");
	        System.out.println("++a: " + (++a));
	        System.out.println("--b: " + (--b));

	        scanner.close();
	}

}
