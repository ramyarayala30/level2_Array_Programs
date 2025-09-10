package arrays_chapter2;

import java.util.Arrays;

//Merge two arrays and find duplicate elements in the merged array.

public class Program_16 {
	
	public static int[] merge(int[]a,int[]b)
	{
		int[]c=new int[a.length+b.length];
		for(int i=0;i<a.length;i++)
		{
			c[i]=a[i];
		}
		for(int i=0;i<b.length;i++)
		{
			c[a.length+i]=b[i];
		}
		return c;
	}
	public static void duplicates(int[]c)
	{
		int visited=Integer.MAX_VALUE;
		for(int i=0;i<c.length;i++)
		{
			int count=0;
			if(c[i]!=visited)
			{
			for(int j=i+1;j<c.length;j++)
			{
				if(c[i]==c[j])
				{
				c[j]=visited;
				count++;
				}
			}
			}
			if(count>0 && c[i]!=visited)
			{
				System.out.println(c[i]);
			}
		}
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5,6};
		int[]b= {2,1,3,1};
		int[]c=merge(a,b);
		System.out.println(Arrays.toString(c));
		duplicates(c);
	}

}
