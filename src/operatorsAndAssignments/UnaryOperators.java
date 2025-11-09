package operatorsAndAssignments;

public class UnaryOperators {

	public static void main(String[] args) {
		
		int a = 10;
		int b = ++a;
		System.out.println("PreIncrement: " + a);
		System.out.println("PreIncrement: " + b);
		
		int c = 10;
		int d = c++;
		System.out.println("PostIncrement: " + c);
		System.out.println("PostIncrement: " + d);
		
		
	}
}
