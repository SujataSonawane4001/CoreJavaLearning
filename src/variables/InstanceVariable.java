package variables;

public class InstanceVariable {
	
	
	String name="Virat";   
	int age=35;       
	
	
	public static void main(String[] args)          // main method(by default main method is static)
	{
		InstanceVariable i1=new InstanceVariable();      // i1 ----> Virat 35
		i1.display();
	}
	
	
	public void display()                           // Non static method
	{
		System.out.println("Name :"+name+"  "+"Age :"+age);
	}
	
	
	
	
	// Instance Variable :- 
	/* i) When a variable is declared inside the class but outside the method, constructor or block such
	 *    type of variable is called as an instance variable
	 * ii)When the value of a variable is varying from object to object then declare such type of variable
	 *    as an instance variable
	 * iii) For an instance variable declaration is not compulsory JVM will provide the default value
	 * iv) Instance variables are directly accessible into non static method but we can not access that in
	 *     static method for that objects needs to be created first
	 * v) Scope of instance variable will be same as scope of an object 
	 */
	
	
	
	
	
	
	
	
	

}
