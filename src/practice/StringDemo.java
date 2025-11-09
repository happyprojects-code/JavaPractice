package practice;

public class StringDemo{

	void method1() {
		String s = "Happy";
		System.out.println((s.charAt(2)));
		int a = s.length();
		System.out.println(a);
	}

	public static void main(String[] args) {

		StringDemo sd = new StringDemo();
		sd.method1();

	}

}
