package main;

public class Test {

	//Q19. Write a Test class. In Test class, write an m1 method which will have static, void and zero-param.
	//Call that method from the main method of Demo class.
	public static void m19() {
		System.out.println("Bhumi is Winning");
	}
	
	//Q20. Write a Test class. In Test class, write an m1 method which will have non-static, void and zero-param. 
	//Call that method from the main method of Demo class.
	public void m20() {
		System.out.println("Bhumi Got the job");
	}
	
	//Q21. Write a Test class. In Test class, write an m1 method which will have non-static, non-void and zero-param. 
	//Call that method from the main method of Demo class.
	public String m21() {
		return "JOB INN JAVA BACKEND 2027!!!";
	}
	
	//Q22. Write a Test class. In Test class, write an add method with two parameters and return its addition. 
	//Call that method from Demo class main method and print returned value in main method itself.
	public int m22(int a, int b) {
		int result= a+b;
		return result;
	}
	
	//Q23. Write a Test class. In Test class, write an add method with two parameters and return its addition.
	//Call that method from Demo class main method and print returned value in main method itself.
	
	
	//Q24. Write a method to calculate the square and cube of a given number. Write a method which will accept one number a
	//and print its square and cube.Call that method from main method.
	public void m24(int a) {
		int square = a*a;
		int cube = a*a*a;
		System.out.println("Suare of a number is: "+square+" "+" Cube of a number is: "+cube);
	}
	
	//Q25. Write a method that checks whether a number is even or odd.
	//Write a method which will accept one number and will check whether the number is even or odd.
	//Call that method from main method.
	public void m25(int n) {
		if(n%2 == 0) {
			System.out.println("EVEN");
		}else {
			System.out.println("ODD");

		}
	}
	
	//Q26. Write a method to find the maximum of two numbers. Write a method which will accept two integer numbers
	//and print the greatest of them. Call that method from main method.
	public void max26(int a, int b) {
		if(a>b) {
			System.out.println("Max: "+ a);
		}else
		{
			System.out.println("Max: "+b);
		}
	}
	
	//Q27. Write a method that returns the average of three numbers. Write a method which will accept three numbers 
	//and return their average. Call that method from main method, catch the average in main method and print it in main method itself.
	public int average27(int a, int b, int c) {
		int average = (a+b+c)/3;
		return average;
	}
	
	//Q28. Write a method that takes a number and returns whether it is positive, negative, or zero.
	//Write a method which takes one number and returns "positive", "negative", or "zero".
	public String num28(int a) {
		if(a>0) {
			return "POSITIVE";
		}
		else if(a<0) {
			return "NEGATIVE";
		}else {
			return "ZERO";
		}		
			
	}
	
	
	//Q29. Write a method that prints the multiplication table of a given number. 
	//Write a method which will accept one number and print its multiplication table.
	public void Multiplication29(int a) {
		for(int i=1; i<=10;i++) {
			int result=a*i;
			System.out.println(result);
		}
		
	}
	
	
	//Q30: Write a method that swaps two numbers using a third variable and without a third variable.
	public void swap30(int a, int b) {
		int temp;
		temp = a;
		a=b;
		b=temp;
		System.out.println("After Swap:"+a+" "+b);
	}
	
	public void swap30withoutTemp(int a, int b) {
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("After Swap:"+a+" "+b);
	}
	
	
	
	
	
	
	
}
