package skill2;
import java.util.*;
public class Conversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int intVal = 100;
        long longVal = intVal;
        float floatVal = longVal;
        double doubleVal = floatVal;

        System.out.println("Implicit Type Conversion (Widening):");
        System.out.println("int to long: " + longVal);
        System.out.println("long to float: " + floatVal);
        System.out.println("float to double: " + doubleVal);

        double d = 99.99;
        float f = (float) d;
        int i = (int) f;
        char c = (char) i;

        System.out.println("\nExplicit Type Conversion (Narrowing):");
        System.out.println("double to float: " + f);
        System.out.println("float to int: " + i);
        System.out.println("int to char: " + c);
	}

}
