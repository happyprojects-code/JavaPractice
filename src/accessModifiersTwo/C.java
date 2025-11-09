package accessModifiersTwo;
import accessModifiersOne.A;

public class C extends A{

	public static void main(String[] args) {
		
		A aObject = new A();
		System.out.println(aObject.d);
//		System.out.println(aObject.c); // A object can't access variable 'c' as its 'protected' and Only C object can access variable 'c'
		
		C cObject = new C();
		System.out.println(cObject.c); // Only C object can access variable 'c'
		
		
	}

}
