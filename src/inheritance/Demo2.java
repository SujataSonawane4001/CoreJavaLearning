package inheritance;

public class Demo2 extends Demo1 {

	public static void main(String[] args) 
	{
		Demo2 d1=new Demo2();
		System.out.println("Value of a :"+d1.a);
		d1.add(25, 25);
		d1.substract(75, 20);
	}
	
	
	public void substract(int a,int b)
	{
		int c=a-b;
		System.out.println("Substraction="+c);
	}
	
	
	// Rules for the Inheritance :- 
	/* i)  When a class is declared with final modifier then that class can't be inherited
	 * ii) When any variable is declared with default, public, protected, static and final then that variable 
	 *     gets inherited successfully but with private accessibility modifier we can not inherit such variable
	 * iii)When any method is declared with default, public, protected, static, final and abstract then such
	 *     method gets inherited successfully but the method with private access modifier can't get inherited
	 * iv) We can not inherit the constructor    
	 */
	
	

}
