package dataTypes;

public class ExplicitTypeCasting {

	public static void main (String[] args) {
		
		int i = 100;
		byte b = (byte) i;
		System.out.println(b);
		
		int j =97;
		char ch = (char) j;
		System.out.println(ch);
		
		
		// Explicit Type Casting in Action Beyond Range - Gives Incorrect data
		
		int y = 130;
		byte z = (byte) y;
		System.out.println(z);
	}
}
