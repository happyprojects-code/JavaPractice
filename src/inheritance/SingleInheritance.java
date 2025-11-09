package inheritance;

public class SingleInheritance{ //  extends java.lang.Object implicitly

	void m1() {
		System.out.println("Inside m1");
	}
	
	public static void main(String[] args) {
		
		SingleInheritance s = new SingleInheritance();
		s.m1();
		System.out.println(s.hashCode());  //  comes from java.lang.Object implicitly
		System.out.println(s.getClass()); // 	comes from java.lang.Object implicitly
		
	}
}
