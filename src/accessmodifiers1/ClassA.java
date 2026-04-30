package accessmodifiers1;

public class ClassA {
	
	public int x=10;
	
	public void print()
	{
		System.out.println("This is the method of ClassA");
	}

	public static void main(String[] args) 
	{
		ClassA c1=new ClassA();
		System.out.println("Value of X :"+c1.x);
		c1.print();
	}

	
	
}

     /* Public     ----> Public method and variables are accessible anywhere
      * Protected  ----> Protected method and variables are accessible outside package also (use inheritance)
      * default    ----> Default method and variables are accessible within package only
      * private    ----> Private method and variables are accessible within class only
      */
       
         
     