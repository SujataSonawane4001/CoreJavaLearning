package array;

public class FindMissingNumber {

	// Program 3 : Find missing number in array
	
	public static void main(String[] args) 
	{
		int[] num= {1,2,4,5,6};
		int sum1=0,sum2=0;
		for(int i=0;i<=num.length-1;i++)
		{
			sum1=sum1+num[i];
		}
		System.out.println("sum1="+sum1);
		
		for(int i=1;i<=6;i++)
		{
			sum2=sum2+i;
		}
		System.out.println("sum2="+sum2);
		
		int missing_num=sum2-sum1;
		System.out.println("Missing num="+missing_num);
		

	}

}
