package accessmodifiers2;

import accessmodifiers1.ClassA;

public class ClassC   {

	public static void main(String[] args) 
	{
		ClassA c1=new ClassA();
		System.out.println("Value of X :"+c1.x);
		c1.print();
	}

}
