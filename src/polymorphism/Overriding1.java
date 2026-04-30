package polymorphism;

public class Overriding1 {

	
	public void method1()
	{
		System.out.println("This is method1 from parent class Overriding1");
	}
	
	public void method2(String name)
	{
		System.out.println("This is method2 from parent class Overriding2 and Name :"+name);
	}
	
	public void method3(int x)
	{
		System.out.println("This is method3 from parent class Overriding2 and Value of X :"+x);
	}

	
	public static void display()
	{
		System.out.println("Method Overriding");
	}
	
	
	// Rules for overriding :-
	/* i)  Method name and parameters must be same
	 * ii) Method return type and access modifiers must be same 
	 * iii)We can not override static method, main method and constructors
	 */
	
}
