package inheritance;

class ParentClass {
	
	public void add()
	{
		int a=10,b=20,c;
		c=a+b;
		System.out.println("Addition="+c);
	}
}

class Child1 extends ParentClass{
	
	public void substract()
	{
		int a=40,b=20,c;
		c=a-b;
		System.out.println("Substraction="+c);
	}
}

class Child2 extends ParentClass {
	
	public void multiply()
	{
		int a=25,b=4,c;
		c=a*b;
		System.out.println("Multiplication="+c);
	}
}


public class Hierarchical {

	public static void main(String[] args) 
	{
		Child1 c1=new Child1();
		c1.add();
		c1.substract();
		
		Child2 c2=new Child2();
		c2.add();
		c2.multiply();
	}

}
