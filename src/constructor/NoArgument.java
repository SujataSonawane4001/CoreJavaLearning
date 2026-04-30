package constructor;

public class NoArgument {
	
	
    String name;
    
    NoArgument()
    {
    	name="Captain Edward Kenway";
    	System.out.println("Name :"+name);
    }
    
    void print()
    {
    	System.out.println("Name :"+name);
    }

	public static void main(String[] args) 
	{
		NoArgument n1=new NoArgument();
		n1.print();
	}

}


    // NoArgument Constructor :- 
    /* i) Programmer basically insert this constructor in a program to initialize the instance variable mostly
     * ii)but value of that instance variable will remain same object to object
     */


     // Difference between default and No Argument Constructor
     /* i) Actually both the constructors are no argument constructor but basic difference between them is 
      *    default constructor is inserted by the compiler internally while no argument constructor is inserted
      *    by the programmer
      */
