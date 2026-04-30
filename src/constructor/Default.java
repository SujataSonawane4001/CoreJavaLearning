package constructor;

public class Default {
	
	public void print()
	{
		System.out.println("Hello");
	}
	
	
	public static void main(String[] args)
	{
		Default d1=new Default();
		d1.print();
	}

	
}




    // Default Constructor :- 
    /* i) When programmer does not insert any type of constructor in a program then on be half of programmer
     *    complier insert one constructor internally in a program such type of constructor is called as
     *    "Default Constructor"
     * ii)We can not see that constructor. and this constructor is no argument constructor
     */


     // Constructor :- 
     /* i) Constructor has same name as class name. and constructor is used to initialize newly created 
           object
      * ii) Constructor gets invoke automatically at the time of object creation
      * iii) Constructor does not have any return type not even void
      * iv) Constructor is also used to initialize the instances variable specially no argument constructor
      * v) Constructors can not gets inherited
      */
