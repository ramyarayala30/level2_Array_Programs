package arrays_chapter2;

import java.util.Arrays;

//Write a Java program to remove an element from an array at a specific position.

public class removing_element_at_specificposition_33 {
	
	public static int[] removing_element(int[]a,int pos)
	{
		int[] newArray=new int[a.length-1];
		int index=0;
		for(int i=0;i<a.length;i++)
		{
			if(i==pos)
			{
				continue;
			}
			newArray[index++]=a[i];
		}
		return newArray;
	}
	
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5};
		int pos=3;
		System.out.println(Arrays.toString(removing_element(a,pos)));
	}

}
