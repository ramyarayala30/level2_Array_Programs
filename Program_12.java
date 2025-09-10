package arrays_chapter2;

import java.util.Arrays;

public class Program_12 {
	
	public static int count(int[]a)
	{
		
		int visited=Integer.MAX_VALUE;
		int count=0;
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
	
	public static int[] removeduplicates(int[]a)
	{
		int ct=count(a);
		int[] newArr=new int[a.length-ct];
		int index=0;
		int visited=Integer.MAX_VALUE;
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
			if(count1>=0 && a[i]!=visited)
			{
				newArr[index++]=a[i];
			}
		}
		return newArr;	
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,4,2,2,6,7,1,2,2,8,7,6,4,3};
		int [] b=removeduplicates(a);
		System.out.print("[");
		for(int i=0;i<b.length;i++)
		{
			System.out.print(b[i]+" ");
		}
		System.out.print("]");
	}

}
