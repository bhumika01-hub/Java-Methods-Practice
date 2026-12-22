package main;

public class Basic1 extends Test{
	
	//Q1: Write a zero-parameter method that displays Hello world.
	public void m1() {
		System.out.println("HelloWorld");
	}
	
	
	//Q2: Write a two param method which will display addition of two numbers
	public void m2(int a, int b) {
		int result = a+b;
		System.out.println("Sum:"+" "+result);
		
	}
	
	//Q3: Write a zero param static method and call from main method
	public static void m3() {
		System.out.println("Static Method ZERO PARAM");
	}
	
	//Q4: Write two Param Static method and call from main method
	public static void m4(int a, int b) {
		int result = a*b;
		System.out.println("two Param Static method " + " Multiply:"+" "+result);
	}
	
	
	//Q5: Write zero param Non-static method and call from main 
	public void m5() {
		System.out.println("Zero param Non-Static method");
	}
	
	
	//Q6: Write two param Non-static method and call from main
	public void m6(int a, int b) {
		int result = a/b;
		System.out.println("two param Non-static method "+" Division: "+result);
	}
	
	//Q7: Write m1 method which will return 10 from it and call that method from main 
	// catch the returned value and display in main method
	public int m7() {
		return 10;
	}
	
	
	//Q8: Write m1 method which will return 10.5 from it and call that method from main 
	// catch the returned value and display in main method
	public float m8() {
		return 10.5f;
	}
	
	
	//Q9: Write m1 method which will return "Sam" from it and call that method from main 
	// catch the returned value and display in main method
	public String m9() {
		return "Sam";
	}
	
	//Q10: Write a add method which will return addition of two float numbers from it,
	//and call that method from main, catch the return value and display in main method
	public float addtion10(float a, float b) {
		float result = a+b;
		return result;
	}
	
	
	//Q11: Write a method m1 which is zero-param, non-static and void method and call it from main method.
	public void m11() {
		System.out.println("zero-param, non-static and void method");
	}
	
	//Q12. Write a method m1 which is two-param, non-static and void method and call it from main method.
	public void m12(int a, int b) {
		int result = a+b;
		System.out.println("Two-param, non-static and void method "+" Add Operation: "+result);
	}
	
	//Q13. Write a method m1 which is zero-param, static and void method and call it from main method.
	public static void m13() {
		System.out.println("zero-param, static and void method");
	}
	
	//Q14. Write a method m1 which is two-param, static and void method and call it from main method.
	public static void m14(int a, int b) {
		int result = a%b;
		System.out.println("two-param, static and void method "+"MoD Operation: "+result);
	}
	
	//Q15. Write a method m1 which is zero-param, static and non-void method and call it from main method
	//and print caught value in main method itself.
	public static String m15() {
		return "Bhumi will do it";
	}
	
	//Q16. Write a method m1 which is two-param, static and non-void method and call it from main method 
	//and print caught value in main method itself.
	public static char m16(char a, char b) {
		return (char)(a+b);
	}
	
	
	//Q17. Write a method m1 which is zero-param, non-static and non-void method and call it from main method
	//and print caught value in main method itself.
	public String m17() {
		return "Bhumi is  winning in 2027";
	}
	
	//Q18. Write a method m1 which is two-param, non-static and non-void method and call it from main method
	//and print caught value in main method itself.
	public String m18(String a, String b) {
		String result = a.concat(b);
		return result;
	}
	
	
	
	
	
	
	}