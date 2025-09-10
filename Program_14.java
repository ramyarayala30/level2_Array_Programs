package arrays_chapter2;

import java.util.Arrays;

// Write a Java program to remove duplicates from a sorted array. 

public class Program_14 {
	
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
	
	public static int count_duplicates(int[]a)
	{
		int count=0;
		int visited=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]!=visited)
			{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					a[j]=visited;
					count++;
				}
			}
			}
		}
		return count;	
	}
	
	public static int[] remove_duplicates(int[]c,int count)
	{
		
		int[] a=sort(c);
		int[] b=new int[a.length-count];
		int index=0;
		int visited=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			int count1=0;
			if(a[i]!=visited)
			{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					a[j]=visited;
					count1++;
				}
				
			}
			}
			if(count>=1 && a[i]!=visited )
			{
				b[index++]=a[i];
			}
		}
		return b;
	}
	
	public static void main(String[] args) {
		
		int[]a= {1,2,3,4,1,2,3,4,6,7,8,7};
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(sort(a)));
		int count=count_duplicates(a);
		int[] arr=remove_duplicates(sort(a),count);
		System.out.println(Arrays.toString(arr));
		
		}
	}

