package main;

public class Basic extends Basic1{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Helllllllooooo....");
		
		Basic1 obj = new Basic1();
		obj.m1();
		
		
		obj.m2(10, 10);
	
		Basic1.m3();
		Basic1.m4(10,10);
		
		
		obj.m5();
		obj.m6(10, 5);
		
		
		
		int len = obj.m7();
		System.out.println(len);
		
		float len1 = obj.m8();
		System.out.println(len1);
		
		String len2 = obj.m9();
		System.out.println(len2);
		
		float len3 = obj.addtion10(10.5f, 10.5f);
		System.out.println(len3);
		
		
		
		
		obj.m11();
		obj.m12(10,20);
		
		Basic1.m13();
		Basic1.m14(10, 2);
		
		
		String s1= Basic1.m15();
		System.out.println(s1);
		
		char s2 = Basic1.m16('a', 'b');
		System.out.println(s2);
		
		String s3 = obj.m17();
		System.out.println(s3);
		
		String s4 = obj.m18("bhumi","pavitra");
		System.out.println(s4);
		
		
		Test.m19();
		Test obj1 = new Test();
		obj1.m20();
		
		String s5 = obj1.m21();
		System.out.println(s5);
		
		int s6 = obj1.m22(10, 100);
		System.out.println(s6);
		
		obj1.m24(10);
		obj1.m25(17);
		
		obj1.max26(56, 100);
		
		int ave = obj1.average27(10, 20, 300);
		System.out.println("Average of three nos. "+ave);
		
		
		String number = obj1.num28(100);
		System.out.println("Given Number is: "+number);
		
		
		obj1.Multiplication29(5);
		
		obj1.swap30(10, 20);
		obj1.swap30withoutTemp(100, 200);
	}
	
}

