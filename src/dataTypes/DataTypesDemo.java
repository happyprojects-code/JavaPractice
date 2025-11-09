package dataTypes;

public class DataTypesDemo {

	public static void main(String[] args) {
		
		byte b =50;
		short s = 150;
		int i = 1000;
		long l = 100000;
		
		char c = 'A';
		
		float f = 3.14f;
		double d = 2.1234;
		
		byte h = 70;
		
		int result = b+h; // We need to convert the sum to 'int' or else type cast to 'byte'
		byte result1 = (byte) (b+h);
		System.out.println(result);
		System.out.println(result1);
		
	}
}
