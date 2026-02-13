package java_Sessions;

public class SwitchCaseConcept {

	public static void main(String[] args) {
		String browser = "opera";

		// int, char, String, byte, and short

		switch (browser) {
		case "chrome":
			System.out.println("Launch chrome browser");
			break;
		case "firefox":
			System.out.println("Launch firefox browser");
			break;

		case "safari":
			System.out.println("Launch safari browser");
			break;
		default:
			System.out.println("plz pass the correct browser: " + browser);
			break;
		case "edge":
			System.out.println("Launch edge browser");
			break;

		}

		// 1 to 100

		int marks = 100;
		switch (marks) {
		case 1:

			break;
		case 2:

			break;

		case 3:

			break;

		case 4:

			break;

		default:
			break;
		}
		
		char c='z';
		switch (c) {
		case 'a':
			System.out.println("a is vowel");
			break;
		case 'e':
			System.out.println("e is vowel");
			break;
		case 'i':
			System.out.println("i is vowel");
			break;
		case 'o':
			System.out.println("o is vowel");
			break;
		case 'u':
			System.out.println("u is vowel");
			break;
		default:
			System.out.println(c+" is a consonent");
			break;
		}

	}

}
