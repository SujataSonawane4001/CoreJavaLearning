package superkeyword;

public class Parent {
	
	int age=20;
	String name;
	Parent()
	{
		System.out.println("This is parent class constructor");
	}
	
	Parent(String name)
	{
		this.name=name;
		System.out.println("Programming Language Name in parent class :"+name);
	}
	
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println("Addition="+c);
	}
	

}
