package inheritance;

class SuperClass {
	
	public void add()
	{
		int a=25,b=10,c;
		c=a+b;
		System.out.println("Addition="+c);
	}
}

class SubClass1 extends SuperClass {
	
	public void substract()
	{
		int a=50,b=10,c;
		c=a-b;
		System.out.println("Substraction="+c);
	}
}


class SubClass2 extends SubClass1 {
	
	public void multiply()
	{
		int a=25,b=4,c;
		c=a*b;
		System.out.println("Multiplication="+c);
	}
}


public class Multilevel {

	public static void main(String[] args) 
	{
		SubClass1 s1=new SubClass1();                  // Child class reference and child class object
		s1.add();
		s1.substract();
		
		SuperClass s2=new SuperClass();                 // Parent class reference and parent class object
		s2.add();
		
		
		SuperClass s3=new SubClass1();                 // Parent class reference and child class object
		s3.add();
		
		
		SubClass2 s4=new SubClass2();                  // Child class reference and child class object
		s4.add();
		s4.substract();
		s4.multiply();
		
		SubClass1 s5=new SubClass1();                  // Parent class reference and parent class object
		s5.add();
		s5.substract();
		
		SubClass1 s6=new SubClass2();                   // Parent class reference and child class object
		s6.add();
		s6.substract();
		

	}
	
}


    // GrandParents(Superclass) --------> Parents(Subclass1) -------> Child(Subclass2)