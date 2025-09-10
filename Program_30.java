package arrays_chapter2;

import java.util.Arrays;

// Sort the prime numbers from two arrays and merge them into a single array.
public class Program_30 {
	
	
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
	
	public static int countprime(int[]a)
	{

		int count=0;
		for(int i=0;i<a.length;i++)
		{
			if(isPrime(a[i]))
			{
				count++;
			}
		}
		return count;
	}
	
	public static int[] primeArray(int[]a)
	{
		int ct=countprime(a);
		int[] primeArray=new int[ct];
		int index=0;
		for(int i=0;i<a.length;i++)
		{
			if(isPrime(a[i]))
			{
				primeArray[index++]=a[i];
			}
		}
		return primeArray;
	}
	public static int[] sort(int[]a)
	{
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]>a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		return a;
	}
	public static int[] merge(int[]a,int[]b)
	{
		int[]c=new int[a.length+b.length];
		for(int i=0;i<a.length;i++)
		{
			c[i]=a[i];
		}
		for(int j=0;j<b.length;j++)
		{
			c[a.length+j]=b[j];
		}
		return c;
	}
	public static void main(String[] args) {
		int[]a= {2,3,5,1,2,3};
		int[]b= {7,11,5,2,9,5};
		System.out.println(countprime(a));
		int[] p1=primeArray(a);
		System.out.println(Arrays.toString(p1));
		int[] p2=primeArray(b);
		System.out.println(Arrays.toString(p2));
		int[] p1sort=sort(p1);
		int[] p2sort=sort(p2);
		int[] mergedArray=merge(p1sort,p2sort);
		System.out.println("merged array is:");
		System.out.println(Arrays.toString(mergedArray));
	}

}
