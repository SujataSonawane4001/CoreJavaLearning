package variables;

public class LocalVariable {
	
	static 
	{
		int x=30;                                                 //  x is local for static block
		System.out.println("Value of x :"+x);
	}

	public static void main(String[] args)                        // x is local for main method
	{
		int y=50;
		System.out.println("Value of x :"+y);
	}
	
	public void method1()                                         // here x is local for method1
	{
		int z=100;
		System.out.println("Value of x :"+z);
	}
	
	
	
	
	
	// Local Variable :- 
	/* i) When any variable is declared inside any block,method or constructor such type of variable is called as
	 *    local variable
	 * ii)Scope of local variable is within the class and within the method only
	 * iii) Local variable is also called as temporary variable because developers used this type of variable
	 *      to save the value temporarily
	 * iv) JVM does not provide any default value for local variable. thats why local variable does not contain
	 *     any default value
	 * v) For local variable initialization is necessary
	 */
	
	
	
	
	
	
	
	
	
	
	

}
