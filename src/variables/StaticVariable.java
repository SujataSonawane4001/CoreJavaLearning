package variables;

public class StaticVariable {
	
	String name;           
	int id;
	static String company="QuantumSoft";
	
	StaticVariable(String n,int i)
	{
		name=n;
		id=i;
	}
	
	void print()
	{
		System.out.println("Name :"+name+"  "+"Id :"+id+"   "+"Company Name :"+company);
	}

	public static void main(String[] args)                         // main method (by default non static)
	{
		StaticVariable s1=new StaticVariable("Nagesh",101);
		s1.print();
		
		StaticVariable s2=new StaticVariable("Sahiti",102);
		s2.print();
		
		StaticVariable s3=new StaticVariable("Sujata",103);
		s3.print();
	}
	
	
	public void show()                                             // non static method
	{
		
	}
	
	
	
	// Static Variable :- 
	/* i) When a variable is declared inside the class but outside any method, constructor or block then 
	 *    but with static keyword such type of variable is called as static variable
	 * ii) If the value of a variable will not change object to object then declare such type of variable
	 *     as static variable
	 * iii) For static variable also initialization is not necessary JVM will provide default value
	 * iv) Static variables are accessible directly in static as well as in non static method
	 * v) Scope of static variable is same as .class file
	 */
	
	

}
