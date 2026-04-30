package interfacedemo;

interface i1 {
	
	int x=50;
	
	public void add();
}

interface i2 {
	int y=100;
	public void substract();
}

class Test {
	int z=150;
	public void multiply()
	{
		int a=25,b=4,c;
		c=a*b;
		System.out.println("Multiplucation="+c);
	}
}


public class Demo extends Test implements i1,i2 {
	
	public static void main(String[] args) 
	{
		Demo d1=new Demo();                           // Child class reference and child class object
		d1.add();
		d1.substract();
		d1.multiply();
		System.out.println("X value :"+Demo.x);
		System.out.println("Y value :"+Demo.y);
		System.out.println("Z Value :"+d1.z);
		
		i1 obj1=new Demo();                           // Parent class reference and child class object 
		obj1.add();
		System.out.println("X value :"+i1.x);
		
		i2 obj2=new Demo();                           // Parent class reference and child class object 
		obj2.substract();
		System.out.println("Y Value :"+i2.y);
	}

	@Override
	public void substract() 
	{
		int a=55,b=10,c;
		c=a-b;
		System.out.println("Substraction="+c);
	}

	@Override
	public void add() 
	{
		int a=25,b=30,c;
		c=a+b;
		System.out.println("Addition="+c);
	}

}
