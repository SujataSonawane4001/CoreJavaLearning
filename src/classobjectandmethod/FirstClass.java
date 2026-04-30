package classobjectandmethod;

public class FirstClass {

	public static void main(String[] args) 
	{
		FirstClass f1=new FirstClass();           // To call non static method inside main method
		f1.add();
		FirstClass.print();

	}
	
	public void add()                                   // Non static method
	{
		int a=25,b=30,c;
		c=a+b;
		System.out.println("Addition="+c);
	}
	
	
	public static void print()                         // Static Method
	{
		System.out.println("Hello");
	}

}
