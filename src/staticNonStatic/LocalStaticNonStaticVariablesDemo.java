package staticNonStatic;

public class LocalStaticNonStaticVariablesDemo {
	
	static String bankName = "SBI";
	String accHoldersName;
	int accNumber;
	float accBalance;
	
	public static void main(String[] args) {
		
		double loanInterestRate = 0.5; // Mandatory to initialize Local variable
		System.out.println(loanInterestRate); // It will give error if we try to print local variable without initializing
		LocalStaticNonStaticVariablesDemo obj = new LocalStaticNonStaticVariablesDemo();
		obj.accHoldersName = "Pritish";
		obj.accNumber = 1235443;
		obj.accBalance = 20000f;
		System.out.println(obj.accHoldersName);
		System.out.println(obj.accNumber);
		System.out.println(obj.accBalance);
		
		System.out.println(LocalStaticNonStaticVariablesDemo.bankName);
		
	}

}
