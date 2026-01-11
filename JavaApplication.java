import java.util.Scanner;
class JavaApplication{
	public static void execution(){
		// ArithmeticOperations.addition(10, 20);
		// ArithmeticOperations.subtraction(20, 10);
		// ArithmeticOperations.multiplication(10 , 5);
		// ArithmeticOperations.division(10, 5);

		// NumberDisplayerSystem.series(10, 15);
		// System.out.println();
		// NumberDisplayerSystem.series(5, -5);

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the starting number: ");
		int start = sc.nextInt();
		System.out.print("Enter the end number: ");
		int end = sc.nextInt();
		NumberDisplayerSystem.series(start, end);
	}
}