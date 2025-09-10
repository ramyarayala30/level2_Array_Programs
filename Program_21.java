package arrays_chapter2;

//Sort only the first two and last two elements in a given array. 

import java.util.Arrays;

public class Program_21 {
	
	public static int[] sortfirst2_last_2(int[]a)
	{
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]<a[j] && (i==0 || i==1 || i==a.length-2 || i==a.length-1) &&(j==0 || j==1 || j==a.length-2 || j==a.length-1))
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
	int[]a= {4,3,2,6,1,2,3,4,5,6,3};
	
	int[] sort=sortfirst2_last_2(a);
	System.out.println(Arrays.toString(sort));
	
}
}
