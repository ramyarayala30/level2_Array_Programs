package arrays_chapter2;

import java.util.Arrays;

public class sum_of_last4_even {
	
	public static boolean isEven(int a)
	{
		if(a%2==0)
		{
			return true;
		}
		return false;
	}
	
	public static int countEven(int[]a)
	{
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			if(isEven(a[i]))
			{
				count++;
			}
		}
		return count;
	}
	public static int[] evenArray(int[]a)
	{
		int ct=countEven(a);
		int[] EvenArray=new int[ct];
		int index=0;
		for(int i=0;i<a.length;i++)
		{
			if(isEven(a[i]))
			{
				EvenArray[index++]=a[i];
			}
		}
		return EvenArray;
		
	}
	
	
	public static void main(String[] args) {
		
		int[]a= {1,2,3,4,5,6,7,8,9};
		int[] evenArray=evenArray(a);
		System.out.println(Arrays.toString(evenArray));
		int sum=0;
		for(int i=evenArray.length-1;i>evenArray.length-5;i--)
		{
			sum=sum+evenArray[i];
		}
		System.out.println(sum);
	}

}
