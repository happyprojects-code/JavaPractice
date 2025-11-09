package wrapperClass;

public class WrapperClassConstructorsDeprecated {

	// In Java 9 and later, the constructors of wrapper classes (like Integer,
	// Double, Boolean, etc.) were deprecated, and then removed in Java 16.

	public static void main(String[] args) {

		int l = 100;
//		Integer a = new Integer(l);		Deprecated
		Integer a = Integer.valueOf(l);
		System.out.println(a);

		String s = "1000";
//		Integer b = new Integer(s);		Deprecated
		Integer b = Integer.valueOf(s);
		System.out.println(b);

	}

}
