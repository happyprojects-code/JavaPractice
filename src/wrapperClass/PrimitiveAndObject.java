package wrapperClass;

public class PrimitiveAndObject {

	public static void main(String[] args) {
		
		int x = 100;
		Integer y = Integer.valueOf(x); // Boxing - Primitive to Object
		System.out.println(y);
		
		int z = y.intValue(); // Unboxing - Object to Primitive
		System.out.println(z);
		

	}

}
