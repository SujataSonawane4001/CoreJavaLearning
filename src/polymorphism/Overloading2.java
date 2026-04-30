package polymorphism;

public class Overloading2 {

	public static void main(String[] args) 
	{
		System.out.println("This is main method of Overloading-2 Class");
		main(25,30);
		Overloading2.print();
		Overloading2.print("Java");
		Overloading2 o2=new Overloading2(200);
		o2.printmsg();
	}
	
	public static void main(int a,int b)
	{
		int c=a+b;
		System.out.println("Addition="+c);
	}
	
	
	static void print()
	{
		System.out.println("This is static print method");
	}
	
	
	static void print(String name)
	{
		System.out.println("Name :"+name);
	}
	
	
	Overloading2()
	{
		System.out.println("This is no argument constructor from overloading2 Class");
	}
	
	Overloading2(int num)
	{
		System.out.println("Parameterized Constructor and Num value is:"+num);
	}
	
	
	public void printmsg()
	{
		System.out.println("We can overload main method, static method and constructors also");
	}
	
    // We can overload main method, static method and constructors also
}

     
