package skill2;
import java.util.*;
public class Wapperclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter an integer: ");
	        int num = scanner.nextInt();
	        Integer wrappedInt = num;
	        System.out.println("Binary representation of " + wrappedInt + " is: " + Integer.toBinaryString(wrappedInt));

	        System.out.print("Enter a character: ");
	        char ch = scanner.next().charAt(0);
	        Character wrappedChar = ch;
	        if (Character.isUpperCase(wrappedChar)) {
	            System.out.println(wrappedChar + " is an uppercase letter.");
	        } else {
	            System.out.println(wrappedChar + " is not an uppercase letter.");
	        }

	        scanner.close();
	}

}
