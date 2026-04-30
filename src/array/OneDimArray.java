package array;

public class OneDimArray {

	public static void main(String[] args) 
	{
		// 1) int array
		int[] num=new int[5];
		num[0]=10;
		num[1]=20;
		num[2]=30;
		num[3]=40;
		num[4]=50;
		
		for(int i=0;i<=num.length-1;i++)
		{
			System.out.println(i);
		}
		
		
		// 2) char array
		char[] vowel= {'a','e','i','o','u'};
		for(int i=0;i<=vowel.length-1;i++)
		{
			System.out.println(vowel[i]);
		}

		
		// 3) String array
		String[] name= {"Rohit","Virat","Suryakumar","Rishabh","Shreyas"};
		for(int i=0;i<=name.length-1;i++)
		{
			System.out.println(name[i]);
		}
	}

}
