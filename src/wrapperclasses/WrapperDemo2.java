package wrapperclasses;



public class WrapperDemo2 {

	public static void main(String[] args) 
	{
		// Scenario 1 :- Conversion of String into -----> int, boolean, char, double
		// i) String ----> int            
		      String a1="10";
		      String a2="20";
		      System.out.println(Integer.parseInt(a1)+Integer.parseInt(a2));   //1020
		      
	    // ii) String ----> boolean
		      String b1="Selenium";
		      String b2="Java";
		      System.out.println(Boolean.parseBoolean(b1)+"  "+Boolean.parseBoolean(b2));
		
		// iii) String ----> char  (This scenario is not possible even after providing char value)
		      String c1="S";
		      String c2="S";                  // "JAVA"---->  ,"Python"
		      System.out.println(c1+c2);
		      
		// iv) String ----> double
		      String d1="20.50";
		      String d2="30.60";
		      System.out.println(Double.parseDouble(d1)+Double.parseDouble(d2));
		      
//-------------------------------------------------------------------------------------------------------------
		      
		 
	     // Scenario 2 :- Conversion of int, boolean, char, double into String
		 // i) int ----> String
		      int i1=50;            // 50 -----> "50"
		      String i2=String.valueOf(i1);
		      System.out.println(i2);
		      
		 // ii)boolean ----> String
		      boolean j1=true;
		      String j2=String.valueOf(j1);
		      System.out.println(j2);
		      
		 // iii) char ----> String
		      char k1='A';
		      String k2=String.valueOf(k1);
		      System.out.println(k2);
		      
		 // iv) double ----> String
		      double l1=50.50;
		      String l2=String.valueOf(l1);
		      System.out.println(l2);
		
		

	}

}
