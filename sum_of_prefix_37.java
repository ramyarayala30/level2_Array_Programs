package arrays_chapter2;

import java.util.Arrays;

public class sum_of_prefix_37 {
	
	public static int[] prefix(int[]a)
	{
		int[] newPrefix=new int[a.length];
		 newPrefix[0]=a[0];
		for(int i=1;i<a.length;i++)
		{
			newPrefix[i]=newPrefix[i-1]+a[i];
		}
		return newPrefix;
	}
	public static void main(String[] args) {
		int[]a= {1,2,3,1,2,2};
		int[] newPrefix=prefix(a);
		System.out.println(Arrays.toString(newPrefix));
	}

}
