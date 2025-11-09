package staticNonStatic;

public class StaticNonStaticSummary {

	static String bankname = "State Bank Of India";
	String accname;
	float balance;
	int amount;

	public static void main(String[] args) {
		double loanInterestRate=7.5;
		System.out.println(StaticNonStaticSummary.bankname);
		StaticNonStaticSummary obj = new StaticNonStaticSummary();
		obj.accname = "Happy";
		obj.balance = 2000.0f;
		obj.amount = 1000;
		int result = (int) (obj.balance + obj.amount);
		System.out.println(obj.accname);
		System.out.println(obj.balance);
		System.out.println(loanInterestRate);
		System.out.println(result);
	}
}
