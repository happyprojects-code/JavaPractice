package staticNonStatic;

public class NonStaticMembersDemo {
	
	NonStaticMembersDemo(){
		System.out.println("Inside the Constructor");
	}
	
	int num;
	
	{
		System.out.println("Inside the Non Static block");
	}
	
	public static void main(String[] args) {
		System.out.println("Inside main");
		new NonStaticMembersDemo();
		new NonStaticMembersDemo();
		new NonStaticMembersDemo();
	}
	
	static {
		System.out.println("Inside the static block");
	}

}
