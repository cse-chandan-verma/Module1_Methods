class ArithmeticOperations{

	public static void addition(int a, int b){
		System.out.println("Value of a : "+ a);
		System.out.println("Value of b : "+ b);
		int addition = a + b;
		System.out.println("Addition of "+a+" and "+b+" is : "+addition);
		System.out.println();
	}

	public static void subtraction(int a, int b){
		System.out.println("Value of a : "+ a);
		System.out.println("Value of b : "+ b);
		int subtraction = a - b;
		System.out.println("Subtraction of "+a+" and "+b+" is : "+subtraction);
		System.out.println();
	}

	public static void multiplication(int a, int b){
		System.out.println("Value of a : "+ a);
		System.out.println("Value of b : "+ b);
		int mul = a * b;
		System.out.println("Multiplication of "+a+" and "+b+" is : "+mul);
		System.out.println();
	}

	public static void division(int a, int b){
		System.out.println("Value of a : "+ a);
		System.out.println("Value of b : "+ b);
		int div = a/b;
		System.out.println("Division of "+a+" and "+b+" is : "+div);
	}

}