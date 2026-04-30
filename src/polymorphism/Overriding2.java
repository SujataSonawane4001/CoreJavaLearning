package polymorphism;

public class Overriding2 extends Overriding1 {

	public static void main(String[] args) 
	{
		Overriding2 o2=new Overriding2();             // Child class reference and child class object                
		o2.method1();
		o2.method2("Method Overriding");
		o2.method3(200);
		o2.print();
		
		Overriding1 o1=new Overriding1();             // Parent class reference and parent class object          
		o1.method1();
		o1.method2("Method Overriding");
		o1.method3(100);
		
		Overriding1 o3=new Overriding2();             // Parent class reference and child class object
		o3.method1();
		o3.method2("Method Overriding");
		o3.method3(500);
		

	}
	
	public void print()
	{
		System.out.println("This is the method from child class");
	}
	
	public void method1()
	{
		System.out.println("This is method1 from child class Overriding2");
	}
	
	public void method2(String name)
	{
		System.out.println("This is method2 from child class Overriding2 and Name :"+name);
	}
	
	public void method3(int x)
	{
		System.out.println("This is method3 from child class Overriding2 and Value of X :"+x);
	}
	
	public static void display()
	{
		System.out.println("Method Overriding");
	}

	
	
}
