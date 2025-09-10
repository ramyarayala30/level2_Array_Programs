package arrays_chapter2;

import java.util.Arrays;

//Sort only the prime elements in a given array. 

public class Program_20 {
	
	public static boolean isPrime(int a)
	{
		for(int j=2;j<a;j++)
			{
				if(a%j==0)
				{
					return false;
				}
			}
		return true;
	}
			
	
	public static int[] sortPrime(int[]a)
	{
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]>a[j] && isPrime(a[i]) && isPrime(a[j]))
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}			
			}
		}
		return a;
	}
	
	public static void main(String[] args) {
		int[]a= {7,-1,-2,6,5,4,3,2,1};
		System.out.println(Arrays.toString(sortPrime(a)));
	}

}

	

