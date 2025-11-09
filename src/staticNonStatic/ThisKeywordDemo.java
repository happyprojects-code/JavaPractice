package staticNonStatic;

public class ThisKeywordDemo {

	int x;

	ThisKeywordDemo() {
		System.out.println(this);
		this.x=20;
		System.out.println(this.x);
		throw new RuntimeException("x not available");
	}

	public static void main(String[] args) {
		new ThisKeywordDemo();
	}

}
