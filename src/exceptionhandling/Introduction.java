package exceptionhandling;


     // Exception :- 
     /* i) Exception is an unwanted or unexpected event which disturbs the normal flow of program execution
      *    occurs at run time
      * ii)Exception Handling :- Providing an alternate way to handle the exception so that normal flow of 
      *                          the program will not get terminate abnormally.
      *                          Exception handling does not mean removing or repairing an exception. It is
      *                          just about to handle the exception.                                                  
      */


  public class Introduction {
	  
	    public static void main(String[] args)
	    {
	    	System.out.println("1");
	    	System.out.println("2");
	    	System.out.println(100/0);
	    	System.out.println("4");
	    	System.out.println("5");
	    }
  }
  
     // Exception Hierarchy :- 
     /* i) In java Object class is the parent class of all the classes
      * ii)Throwable is the parent class of Exception class and Error class. i,e Exception and error class 
      *    inherits the Throwable Class
      * iii) ClassNotFoundException, NoSuchMethodException, IOException, SQLException etc. these exceptions are
      *     the part of Exception Class while VirtualMachineError, OutOfMemoryError, LinkageError
      * iv) Object ----> Throwable -----> i) Exception Class  ii) Error Class
      */
      
  
  
  
     // Difference between Exception and Error :- 
     /* i) Exception occurs mainly due to programming mistakes while error occurs due to lack of system 
      *    resources (System has less RAM, Weak Processor, No space in memory)
      * ii)We can recover the exceptions by handling them but we can not recover the errors. (For that we 
      *    need to contact with system administrator)
      * iii) Exceptions are of two types i) Compile time exception(Checked Exception)  ii) Run time exception
      *      (unchecked Exception) while the error is of only single type i,e Run Time 
      * iv) ClassNotFoundException, NoSuchMethodException, IOException, SQLException etc. these exceptions are
      *     the part of Exception Class while VirtualMachineError, OutOfMemoryError, LinkageError
      */
  
      // All the exception occurs at run time only. No exception occurs at compile time
     
    

