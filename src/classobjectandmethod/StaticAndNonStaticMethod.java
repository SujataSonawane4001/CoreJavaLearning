package classobjectandmethod;

public class StaticAndNonStaticMethod {

	public static void test()                             // Static Method
	{
		System.out.println("Static method");
	}

	public void demo()                                    // Non static method
	{
		System.out.println("Non-Static method");
	}

	public static void main(String[] args) 
	{
		StaticAndNonStaticMethod m1=new StaticAndNonStaticMethod();
		m1.demo();
		StaticAndNonStaticMethod.test();
		test();
	}
	
	
	
	
}
