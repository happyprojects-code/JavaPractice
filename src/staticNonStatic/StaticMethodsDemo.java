package staticNonStatic;

public class StaticMethodsDemo {

	public static void main(String[] args) {
		
		System.out.println("Inside main");
		StaticMethodsDemo.method1();
	}
	
	static int num;
	
	static void method1() {
		System.out.println("Inside static method");
	}
	
	static {
		System.out.println("Inside the static block");
		StaticMethodsDemo.method1();
		System.out.println(StaticMethodsDemo.num);
	}
}
