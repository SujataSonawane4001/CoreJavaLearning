package operators;

public class Operators {

	public static void main(String[] args) 
	{
		// 1) Arithmetic Operators
		int a=36,b=5,c;
        c=a+b;
        System.out.println("Addition="+c);
        c=a-b;
        System.out.println("Substraction="+c);
        c=a*b;
        System.out.println("Multiplication="+c);
        c=a/b;    
        System.out.println("Division="+c);
        c=a%b;    
        System.out.println("Modulo division="+c);
        
        
        
        // 2) Logical && operators
        System.out.println(10>2 && 2<10);  // true
        System.out.println(10>2 && 2>10);  // false
        System.out.println(10<2 & 2<10);   // false
        System.out.println(10<2 & 2>10);   // false
        
        
        // 3) Logical || operators
        System.out.println(10>2 | 2<10);   // true
        System.out.println(10>2 | 2>10);   // true
        System.out.println(10<2 || 2<10);  // true
        System.out.println(10<2 || 2>10);  // false
        
        
        // 4) Increment and Decrement operators
        // 4.1 :- Pre increment operator
        int x1=10;
        int x2=++x1;  // Value of x1 will increase by one then that same value will assign to x2
        System.out.println("Value of x2 :"+x2+" "+"Value of x1 :"+x1);
        
        
        // 4.2 :- Post increment operator
        int y1=20;
        int y2=y1++;  // Value of y1 will assign to y2 then value of y1 will increase by one
        System.out.println("Value of y2 :"+y2+" "+"Value of y1 :"+y1);
        
        
        // 4.3 :- Pre decrement operator
        int n1=30;
        int n2=--n1;   // Value of n1 will decrease by one then that same value will assign to n2
        System.out.println("Value of n2 :"+n2+" "+"Value of n1 :"+n1);
        
        
        // 4.4 :- Post decrement operator
        int m1=40;
        int m2=m1--;   // Value of m1 will assign to m2 then value of m1 will decrease by one
        System.out.println("Value of m2 :"+m2+" "+"Value of m1 :"+m1);
        
        
        
        // 5) Ternary Operator
        int x=20,y=5;
        String result=(x>y)?"X value is greater":"Y Value is greater";
        System.out.println("Result :"+result);
        
        
        // 6) Relational operators
        boolean b1=10>2;
        System.out.println("Result :"+b1);
        boolean b2=10<2;
        System.out.println("Result :"+b2);
        boolean b3=20>=10;
        System.out.println("Result :"+b3);
        boolean b4=20<=10;
        System.out.println("Result :"+b4);
        int b5=50,b6=50;
        System.out.println("Result :"+(b5==b6));
        int b7=20,b8=30;
        System.out.println(b7!=b8);   // "!=" ---> This is not operator
        
        /* i) basically in java == is called as comparison operator
         * ii)it verifies that variable b5 and variable b6 holds the same value or not
         */
        
        
        
        
   }

}
