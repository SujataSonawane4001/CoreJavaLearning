package polymorphism;

public class JustDemo {

	public static void main(String[] args) 
	{
		JustDemo j1=new JustDemo();
		j1.add(25, 50);
		double c=j1.add(20, 50.40);
		System.out.println("Addition="+c);
		int d=j1.add(20, 30, 40);
		System.out.println("Addition="+d);
	}
	
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println("Addition="+c);
	}
	
	public double add(int a,double b)
	{
		double c=a+b;
		return c;
	}
	
	protected int add(int a,int b,int c)
	{
		int d=a+b+c;
		return d;
	}
	
	
   // Rules for method overloading :- 
   /* i)  Method name must be same but parameters must be different
	* ii) Access modifiers and return type doesn't matter
	* iii)Regarding parameters either we can change the no. of arguments, order of arguments or we can change the data types
	*/

}
