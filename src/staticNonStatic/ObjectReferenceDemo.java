package staticNonStatic;

public class ObjectReferenceDemo {

	int x;
	static int y;
	
	public static void main(String[] args) {
	ObjectReferenceDemo ord = new ObjectReferenceDemo();
	System.out.println(ord.x);
	System.out.println(ObjectReferenceDemo.y);
	}
}
