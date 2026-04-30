package parameters;

public class ParameterDemo {

	public static void main(String[] args) 
	{
		ParameterDemo p1=new ParameterDemo();
		p1.add(25, 50);
		int c=p1.substract(50, 20);
		System.out.println("Substraction="+c);
	}
	
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println("Addition="+c);
	}
	
	public int substract(int a,int b)
	{
		int c=a-b;
		return c;
	}
	
	
	

}
