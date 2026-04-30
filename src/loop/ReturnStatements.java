package loop;


public class ReturnStatements {
	
	
	  public float add()
	  {
		 float a=20.20f,b=30.30f,c;
		 c=a+b;
		 return c;
	  }
	
	  public static void main(String[] args)
	  {
		  ReturnStatements r1=new ReturnStatements();
		  float c=r1.add();
		  System.out.println("Addition="+c);
	  }
	   
	  
	 
	  
  }
