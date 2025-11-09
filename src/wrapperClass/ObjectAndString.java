package wrapperClass;

public class ObjectAndString {

	public static void main(String[] args) {
		
		int x = 1000;
		Integer y = Integer.valueOf(x);
		
		String s = y.toString();
		System.out.println(s);
		
		Integer z = Integer.valueOf(s);
		System.out.println(z);
	}

}
