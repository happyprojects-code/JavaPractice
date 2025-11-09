package practice;

public class CommandLineArguments {

	public static void main(String[] args) {

		int length = args.length;

		if (length == 0) {
			System.out.println("No arguments passed");
		} else {
			System.out.println("Arguments passed count : " + length);

			for (int i = 0; i < length; i++) {
				System.out.println(args[i]);

			}
		}

	}

}
