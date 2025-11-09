package accessModifiersOne;

public class A {
	
	private int a = 1;
	int b = 2;
	protected int c = 3;
	public int d = 4;
	
	public static void main(String[] args) {
		
		A aObject = new A();
				
		System.out.println(aObject.a);
		System.out.println(aObject.b);
		System.out.println(aObject.c);
		System.out.println(aObject.d);
		
		
	}

}
